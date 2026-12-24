"""Static checks for rules.csv: run from the mod folder after gen_rules.py."""
import csv, json, re, sys
rows = list(csv.DictReader(open('data/campaign/rules.csv', encoding='utf-8')))
java = open('src/uafss/rulecmd/UAFSS.java', encoding='utf-8').read()
actions = set(re.findall(r'case "([^"]+)":', java))
java_ex = open('src/uafss/rulecmd/UAFSSEx.java', encoding='utf-8').read()
actions_ex = set(re.findall(r'case "([^"]+)":', java_ex))
java_rs = open('src/uafss/rulecmd/UAFSSRescue.java', encoding='utf-8').read()
actions_rs = set(re.findall(r'case "([^"]+)":', java_rs))
java_wreck = open('src/uafss/rulecmd/UAFSSWreck.java', encoding='utf-8').read()
actions_wreck = set(re.findall(r'case "([^"]+)":', java_wreck))
settings = json.load(open('data/config/settings.json'))
ills = set(settings['graphics']['illustrations'])
ids_java = open('src/uafss/UAFSS_Ids.java', encoding='utf-8').read()
people = set(re.findall(r'"(uafss_[a-z_]+)"', ids_java)) | {"uaf_niaauroria", "uaf_alexandra"}
errors = []
seen = set()
selected = set()
offered = {}
for r in rows:
    rid = r['id']
    if not rid or rid.startswith('#'):
        continue
    if rid in seen: errors.append('duplicate id ' + rid)
    seen.add(rid)
    for line in (r['conditions'] + '\n' + r['script']).split('\n'):
        line = line.strip().lstrip('!')
        if line.startswith('UAFSS '):
            parts = line.split()
            if parts[1] not in actions: errors.append('%s: unknown UAFSS action %s' % (rid, parts[1]))
            if parts[1] == 'image' and 'uafss_' + parts[2] not in ills: errors.append('%s: missing illustration %s' % (rid, parts[2]))
            if parts[1] in ('personVisual', 'relPerson', 'removeVanillaContact') and parts[2] not in people: errors.append('%s: unknown person %s' % (rid, parts[2]))
        if line.startswith('UAFSSEx '):
            parts = line.split()
            if parts[1] not in actions_ex: errors.append('%s: unknown UAFSSEx action %s' % (rid, parts[1]))
        if line.startswith('UAFSSRescue '):
            parts = line.split()
            if parts[1] not in actions_rs: errors.append('%s: unknown UAFSSRescue action %s' % (rid, parts[1]))
        if line.startswith('UAFSSWreck '):
            parts = line.split()
            if parts[1] not in actions_wreck: errors.append('%s: unknown UAFSSWreck action %s' % (rid, parts[1]))
        if line.startswith('BeginConversation') and line.split()[1] not in people: errors.append(rid + ': unknown person in BeginConversation')
    for b in re.findall(r'AddBarEvent (\S+)', r['script']):
        offered.setdefault(b, rid)
    # PopulateOptions also fires in conversations with people, so a market option must ask for the market's main menu
    if r['trigger'] == 'PopulateOptions' and not re.search(r'^\$(menuState|id|isPerson)\b', r['conditions'], re.M):
        errors.append(rid + ': PopulateOptions without $menuState == main or a person condition')
    m = re.match(r'\$option == (\S+)', r['conditions'])
    if r['trigger'] == 'DialogOptionSelected' and m: selected.add(m.group(1))
    for o in r['options'].split('\n'):
        if o.strip():
            parts = o.split(':', 2)
            if len(parts) < 3: errors.append(rid + ': bad option ' + o)
            else: offered.setdefault(parts[1], rid)
vanilla = {'backToBar', 'cutCommLink', 'retire_gracefullyConfirm', 'fleetconv_back', 'fleetconv_close'}
for oid, rid in offered.items():
    if oid not in selected and oid not in vanilla and oid not in ('uafss_deliverBlocked', 'uafss_pickupBlocked', 'uafss_negoMeetBlocked'):
        errors.append('option %s (offered in %s) has no handler' % (oid, rid))
for oid in selected:
    if oid not in offered and not oid.startswith(('uafss_comms_', 'uafss_c_menu', 'uafss_nego_')):
        errors.append('handler for %s but nobody offers it' % oid)
print('\n'.join(errors) or 'rules.csv OK: %d rules' % len(seen))
sys.exit(1 if errors else 0)
