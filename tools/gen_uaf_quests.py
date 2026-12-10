# Regenerate docs/UAF_sidestories/uaf-compendium/quests from the UAF mod.
# Usage: python tools/gen_uaf_quests.py <mods/UAF/data/campaign/rules.csv> <mods/UAF/data/config/settings.json> <output dir>
# Quest-line grouping uses row ranges of rules.csv (UAF v0.8.5); update Q if the file changes.
import csv, re, os, sys, json, collections
SRC, SETTINGS, OUT = sys.argv[1], sys.argv[2], sys.argv[3]
rows = list(csv.reader(open(SRC, encoding='utf-8', errors='replace')))
img = dict(re.findall(r'"([A-Za-z0-9_]+)"\s*:\s*"(graphics/[^"]+)"', open(SETTINGS, encoding='utf-8', errors='replace').read()))

# quest line -> [(part slug, part title, [(start,end)])]
Q = [
 ("01-greetings-commission-keycard-turnin", "Fleet greetings, Nia commission intro, keycard turn-in", [(None, None, [(1,36)])]),
 ("02-tilted-dagger", "Tilted Dagger (Yimie & Mizuki quest)", [
   ("part-1-investigation", "Part 1: Investigation", [(36,179)]),
   ("part-2-vindication", "Part 2: Vindication", [(179,331)]),
   ("part-3-pursuit-finale", "Part 3: Pursuit (finale)", [(331,471)])]),
 ("03-mysterious-kitten", "Mysterious Kitten (cat chase minigame)", [(None, None, [(471,601)])]),
 ("04-project-lynx", "Project Lynx upgrades and final mission", [(None, None, [(601,688)])]),
 ("05-nia-vnsector-hub", "Nia Auroria: chat hub, gifts, access levels, commission, missions", [
   ("chat-and-questions", "Chat, snacks and market questions", [(688,742)]),
   ("gifting", "Gifting (Alexandra, Inari, Queen, Roboqueen, Nia)", [(742,789)]),
   ("access-levels", "Access levels 1-3 and Omniscan", [(789,837)]),
   ("commission-and-missions", "Commission, pardon, mission list", [(837,880)])]),
 ("06-inari", "Inari conversations", [(None, None, [(880,893)])]),
 ("07-alexandra", "Alexandra: conversations, missions, Persephone, rep rewards", [
   ("conversation-and-tutorial", "Conversation and tutorial delivery mission", [(893,937)]),
   ("contact-missions", "Contact missions (extraction, dead drop, spysat, procurement)", [(937,975)]),
   ("neoyselif-and-persephone", "Neoyselif, Purcellyra and Persephone Natasya", [(975,1140)]),
   ("cherry-vanguard-max-rep", "Max rep reward: Cherry Vanguard", [(1140,1151)])]),
 ("08-favonius", "Favonius: affiliate program and war memorial", [
   ("affiliate-program", "Affiliate program", [(1151,1165)]),
   ("war-memorial", "Tourism war memorial", [(1225,1254)])]),
 ("09-queens", "Queen Aeria and Roboqueen", [
   ("roboqueen", "Roboqueen conversations", [(1165,1181)]),
   ("queen-aeria", "Queen Aeria conversations and Automata High Command access", [(1181,1225)]),
   ("max-rep-and-neuko", "Max rep rewards (Queen, Novaeria) and Neuko core exchange", [(1496,1547)])]),
 ("10-ice-cream-red-flag-and-mayu", "Ice Cream Red Flag event and Mayu", [
   ("ice-cream-red-flag", "Favonius ice cream / Red Flag event", [(1254,1292)]),
   ("mayu-comm-channel", "Mayu comm channel and Orbital Works services", [(1292,1406)]),
   ("mayu-hidden-rewards", "Mei Yu / Nonayen hidden rewards", [(1406,1424)])]),
 ("11-solvy-recruitment", "Solvernia (Solvy) chat and recruitment", [(None, None, [(1424,1492)])]),
 ("12-keycards-sophia-crates-misc", "Keycard store, Sophia, crates and misc hooks", [(None, None, [(1492,1496),(1547,1602)])]),
 ("13-lingering-echoes", "Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress", [
   ("lyora-main", "Lingering Echoes main and Lyora", [(1602,1665)]),
   ("davos-the-crow", "Davos 'The Crow' Tamor", [(1665,1691)]),
   ("mimic-bounty", "Mimic bounty docket", [(1691,1715)]),
   ("black-sorceress", "Black Sorceress cameo", [(1715,1726)])]),
 ("14-market-text-and-vnsector-framework", "Market flavour text and VNSector framework", [(None, None, [(1726,1759)])]),
]

class R: pass
rules, disabled = [], []
loc = {}  # row -> (qi, pi)
for qi,(qs,qt,parts) in enumerate(Q):
  for pi,(ps,pt,ranges) in enumerate(parts):
    for a,b in ranges:
      for i in range(a,b): loc[i]=(qi,pi)
assert all(i in loc for i in range(1,len(rows)) if rows[i] and rows[i][0].strip()), [i for i in range(1,len(rows)) if rows[i] and rows[i][0].strip() and i not in loc]
byid = {}
sections = collections.defaultdict(list)  # (qi,pi) -> [(header, [rules])]
for i in range(1,len(rows)):
  x = (rows[i]+['']*7)[:7]
  if not x[0].strip(): continue
  key = loc[i]
  if x[0].startswith('#'):
    if x[1].strip():  # commented-out rule
      disabled.append((key, x)); continue
    sections[key].append((x[0].lstrip('#').strip() + ((' — ' + x[1].strip()) if x[1].strip() else ''), []))
    continue
  r = R(); r.row=i; r.id,r.trig,r.cond,r.script,r.text,r.opts,r.notes = [s.strip() if k<3 else s for k,s in enumerate(x)]
  r.key = key
  if not sections[key]: sections[key].append(("(no section header)", []))
  sections[key][-1][1].append(r)
  rules.append(r); byid[r.id]=r

def lines(s): return [l.strip() for l in s.replace('\r','').split('\n') if l.strip()]
def parse_opts(s):
  out=[]
  for l in lines(s):
    m = re.match(r'^(?:(\d+):)?([^:]+):(.*)$', l)
    if m: out.append((m.group(2).strip(), m.group(3).strip(), l))
    else: out.append((l, '', l))
  return out
for r in rules:
  r.options = parse_opts(r.opts)
  r.optcond = [m for m in re.findall(r'\$option\s*==\s*(\S+)', r.cond)]
  r.fires = re.findall(r'^\s*(FireBest|FireAll)\s+(\S+)', r.script, re.M)
  r.baradds = []
  for l in lines(r.script):
    m = re.match(r'AddBarEvent\s+(\S+)\s+"([^"]*)"(?:\s+"([^"]*)")?', l)
    if m: r.baradds.append((m.group(1), m.group(2))); r.bardesc = getattr(r,'bardesc',[]) + ([m.group(3)] if m.group(3) else [])
# indexes
by_option = collections.defaultdict(list); by_trig = collections.defaultdict(list)
for r in rules:
  for o in r.optcond: by_option[o].append(r)
  by_trig[r.trig].append(r)
enable = collections.defaultdict(list); tooltip = collections.defaultdict(list); story = collections.defaultdict(list)
for r in rules:
  for l in lines(r.script):
    m = re.match(r'SetEnabled\s+(\S+)\s+(\S+)', l)
    if m: enable[m.group(1)].append((r, m.group(2)))
    m = re.match(r'SetTooltip\s+(\S+)\s+"([^"]*)"', l)
    if m: tooltip[m.group(1)].append((r, m.group(2)))
    m = re.match(r'SetStoryOption\s+(\S+)\s+(\d+)', l)
    if m: story[m.group(1)].append((r, m.group(2)))

by_option = collections.defaultdict(list); by_trig = collections.defaultdict(list)
for r in rules:
  for o in r.optcond: by_option[o].append(r)
  by_trig[r.trig].append(r)
# hub triggers: generic engine menus or triggers whose rules span several parts
ENGINE_T = {'PopulateOptions','MarketPostDock','OpenCommLink','PickGreeting','AddBarEvents','BeginFleetEncounter','OpenInteractionDialog','TradePanelFlavorText'}
HUB = set(t for t,l in by_trig.items() if t in ENGINE_T or len(set(x.key for x in l))>1)
GENERIC = {'cutCommLink','cutCommLinkPolite','marketVisitBar','defaultLeave'}
# edges
edges = []  # (src, dst, label, kind)
for r in rules:
  for oid, otext, _ in r.options:
    if oid in GENERIC: continue
    for d in by_option.get(oid, []): edges.append((r, d, otext or oid, 'opt'))
  for oid, otext in r.baradds:
    for d in by_option.get(oid, []): edges.append((r, d, otext, 'bar'))
  for kind, t in r.fires:
    if t in HUB: continue
    for d in by_trig.get(t, []): edges.append((r, d, f'{kind} {t}', 'fire'))
incoming = collections.defaultdict(list); outgoing = collections.defaultdict(list)
for e in edges: outgoing[e[0].id].append(e); incoming[e[1].id].append(e)

def folder(key):
  qi,pi = key; qs,_,parts = Q[qi]; ps = parts[pi][0]
  return os.path.join(qs, ps) if ps else qs
def path(r): return os.path.join(folder(r.key), r.id + '.md')
def link(frm_dir, r, label=None):
  rel = os.path.relpath(os.path.join(OUT, path(r)), frm_dir).replace(os.sep,'/')
  return f'[{label or r.id}]({rel})'
def partname(key):
  qi,pi = key; qs,qt,parts = Q[qi]; return qt + (f' / {parts[pi][1]}' if parts[pi][0] else '')

VARRE = re.compile(r'\$[A-Za-z_][\w.]*')
def setvars(script):
  out=[]
  for l in lines(script):
    if l.startswith('#'): continue
    m = re.match(r'^(\$[\w.]+)\s*(=|\+\+|--|\+=|-=)\s*(.*)$', l)
    if m: out.append(l); continue
    m = re.match(r'^unset\s+(\$[\w.]+)', l)
    if m: out.append(l)
  return out
def visuals(script):
  out=[]
  for l in lines(script):
    w = l.split()
    if not w or l.startswith('#'): continue
    c = w[0]
    if c == 'ShowImageVisual' and len(w)>1:
      out.append(f'Illustration `{w[1]}`' + (f' → `{img[w[1]]}`' if w[1] in img else ' (vanilla/other illustration id)'))
    elif c in ('ShowPersonVisual','ShowSecondPerson','ShowThirdPerson','BeginConversation'):
      ids = [a for a in w[1:] if a not in ('true','false')]
      p = ids[0] if ids else '(active person)'
      what = {'ShowPersonVisual':'Portrait of','ShowSecondPerson':'Second portrait','ShowThirdPerson':'Third portrait','BeginConversation':'Conversation with (portrait)'}[c]
      out.append(f'{what} `{p}`' + (f' → `{img[p]}`' if p in img else ''))
    elif c in ('HideSecondPerson','HideFirstPerson','ShowDefaultVisual','RestoreSavedVisual','SaveCurrentVisual'):
      out.append(f'`{c}`')
    elif c in ('UAFScenePlayBGM','PlayCustomSFX','UAFModularSFXPlayer','UAFPlayDefaultMusic'):
      out.append(f'Sound/music: `{l}`')
  return out
def addtexts(script):
  return [l for l in lines(script) if re.match(r'^(AddText|AddTextSmall)', l)]
def md_esc_block(t):
  return '\n'.join('> ' + l if l.strip() else '>' for l in t.replace('\r','').split('\n'))

def cond_list(c):
  return [l for l in lines(c)]

os.makedirs(OUT, exist_ok=True)
# ---- event files
for r in rules:
  d = os.path.join(OUT, folder(r.key)); os.makedirs(d, exist_ok=True)
  o=[]
  o.append(f'# {r.id}\n')
  o.append(f'_Quest line: {partname(r.key)} · rules.csv row {r.row+1} · [back to chart](README.md)_\n')
  o.append('## Event name (rules.csv id)\n')
  o.append(f'`{r.id}`\n')
  o.append('## How it starts / trigger\n')
  o.append(f'- **Trigger:** `{r.trig}`')
  if r.trig == 'DialogOptionSelected' and r.optcond:
    o.append(f'- Fires when the player picks option `{"`, `".join(r.optcond)}`.')
  inc = incoming.get(r.id, [])
  if inc:
    o.append('- **Reached from:**')
    seen=set()
    for s,_,lab,k in inc:
      if (s.id,lab) in seen: continue
      seen.add((s.id,lab))
      how = {'opt':'option','bar':'bar event','fire':'script'}[k]
      o.append(f'  - {link(d, s)} ({how}: "{lab}")' + ('' if s.key==r.key else f' _[{partname(s.key)}]_'))
  elif r.trig == 'DialogOptionSelected':
    o.append('- No rule in rules.csv offers this option; it is added by the mod\'s Java code or by the base game.')
  else:
    o.append(f'- Fired by the game or the mod\'s Java code whenever `{r.trig}` runs and the conditions below are true.')
  o.append('')
  o.append('## Conditions and variables checked\n')
  cl = cond_list(r.cond)
  if cl:
    o.append('```\n' + '\n'.join(cl) + '\n```\n')
    vs = sorted(set(VARRE.findall(r.cond)))
    if vs: o.append('Variables / flags checked: ' + ', '.join(f'`{v}`' for v in vs) + '\n')
    cmds = sorted(set(l.split()[0] for l in cl if not l.startswith('$') and not l.startswith('!') ))
    if cmds: o.append('Condition commands: ' + ', '.join(f'`{c}`' for c in cmds) + '\n')
  else:
    o.append('_None (always matches its trigger)._\n')
  sv = setvars(r.script)
  if sv:
    o.append('Variables / flags set:\n')
    o.append('```\n' + '\n'.join(sv) + '\n```\n')
  o.append('## Text shown\n')
  if r.text.strip():
    o.append(md_esc_block(r.text.strip()) + '\n')
    if re.search(r'^\s*OR\s*$', r.text, re.M): o.append('_`OR` lines separate random variants; the game shows one of them._\n')
  for bd in getattr(r,'bardesc',[]):
    o.append('Bar description shown in the bar menu:\n\n' + md_esc_block(bd) + '\n')
  at = addtexts(r.script)
  if at:
    o.append('Extra text added by script:\n')
    o.append('```\n' + '\n'.join(at) + '\n```\n')
  if not r.text.strip() and not at and not getattr(r,'bardesc',None): o.append('_No text._\n')
  o.append('## Images shown\n')
  v = visuals(r.script)
  o.append('\n'.join('- ' + x for x in v) + '\n' if v else '_No image change._\n')
  o.append('## Player options\n')
  if r.options or r.baradds:
    for oid, otext, raw in r.options + [(a,b,'') for a,b in r.baradds]:
      o.append(f'- **"{otext}"** (`{oid}`)')
      tg = by_option.get(oid, [])
      if oid in GENERIC: o.append('  - Leads to: standard game option (closes the comm link or returns to the market menu)')
      elif tg: o.append('  - Leads to: ' + ', '.join(link(d, t) + ('' if t.key==r.key else f' _[{partname(t.key)}]_') for t in tg))
      else: o.append('  - Leads to: no rule in rules.csv (handled by Java code or the base game)')
      av=[]
      for er, val in enable.get(oid, []):
        cc = '; '.join(l for l in cond_list(er.cond)) or 'always'
        av.append(f'set {"enabled" if val=="true" else "disabled"} by {link(d, er)} when `{cc}`')
      for sr, n in story.get(oid, []): av.append(f'costs {n} story point(s) (set by {link(d, sr)})')
      for tr, tt in tooltip.get(oid, []): av.append(f'tooltip: "{tt}"')
      if av:
        o.append('  - Availability:')
        for a in av: o.append('    - ' + a)
      else: o.append('  - Availability: always shown')
    o.append('')
  else:
    o.append('_No options of its own._\n')
  if r.fires:
    o.append('Also runs: ' + ', '.join(f'`{k} {t}`' + (' (generic/shared menu trigger)' if t in HUB else (' → ' + ', '.join(link(d,x) for x in by_trig.get(t,[])) if by_trig.get(t) else '')) for k,t in r.fires) + '\n')
  o.append('## Full script\n')
  o.append('```\n' + (r.script.strip() or '(empty)') + '\n```\n')
  if r.notes.strip(): o.append('## Developer notes\n\n' + md_esc_block(r.notes.strip()) + '\n')
  open(os.path.join(d, r.id + '.md'), 'w', encoding='utf-8').write('\n'.join(o))

# ---- charts and READMEs
def mlabel(t, n=60):
  t = re.sub(r'\s+', ' ', t).strip()
  if len(t) > n: t = t[:n-1] + '…'
  return t.replace('"', '#quot;').replace('|','/').replace('<','‹').replace('>','›').replace('[','(').replace(']',')').replace('{','(').replace('}',')')
ENGINE = None
def short(rid, pre):
  return rid[len(pre):] if pre and rid.startswith(pre) and len(rid) > len(pre)+2 else rid
def common_prefix(ids):
  if len(ids) < 2: return ''
  best = ''
  for i in ids:
    for m in re.finditer(r'(?<=[a-z0-9_])(?=[A-Z_])', i):
      p = i[:m.start()]
      if len(best) < len(p) <= 35 and len(p) >= 6 and sum(x.startswith(p) and len(x) > len(p)+2 for x in ids) >= 0.7*len(ids):
        best = p
  return best
def chunks(key):
  secs = [(h,l) for h,l in sections[key] if l]
  total = sum(len(l) for _,l in secs)
  if total <= 45: return [('', [r for _,l in secs for r in l])]
  out=[]; cur=[]; heads=[]
  for h,l in secs:
    if cur and len(cur)+len(l) > 35:
      out.append((heads[0] + (f' … {heads[-1]}' if len(heads)>1 else ''), cur)); cur=[]; heads=[]
    cur += l; heads.append(h)
  if cur: out.append((heads[0] + (f' … {heads[-1]}' if len(heads)>1 else ''), cur))
  return out
def chart(key, rs, chartno, pre):
  ids = {r.id: f'n{i}' for i,r in enumerate(rs)}
  inchart = set(ids)
  def where(r):
    if r.key != key: return partname(r.key)
    return f'chart {chartno.get(r.id, "?")}'
  ext = {}
  L = ['```mermaid', 'flowchart TD']
  starts = collections.OrderedDict()
  def extnode(r):
    if r.id not in ext:
      ext[r.id] = f'x{len(ext)}'
      lbl = short(r.id, pre) if r.key == key else r.id
      L.append(f'  {ext[r.id]}>"↗ {mlabel(lbl,70)}<br/>({mlabel(where(r),50)})"]')
    return ext[r.id]
  for r in rs:
    L.append(f'  {ids[r.id]}["{mlabel(short(r.id, pre), 80)}"]')
  for r in rs:
    inc = [e for e in incoming.get(r.id, []) if e[0].id in inchart]
    if not inc:
      other = incoming.get(r.id, [])
      if other:
        done=set()
        for s_,_,lab,k in other[:4]:
          if s_.id in done: continue
          done.add(s_.id)
          arrow = '-.->' if k=='fire' else '-->'
          L.append(f'  {extnode(s_)} {arrow}|"{mlabel(lab)}"| {ids[r.id]}')
        continue
      if r.trig == 'DialogOptionSelected':
        trig = 'Option added by Java code: ' + (r.optcond[0] if r.optcond else '?')
      else:
        trig = 'Trigger: ' + r.trig
      if trig not in starts:
        starts[trig] = f's{len(starts)}'; L.append(f'  {starts[trig]}(["▶ {mlabel(trig,80)}"])')
      L.append(f'  {starts[trig]} --> {ids[r.id]}')
  seen=set(); fhub={}
  for s_,dd,lab,k in edges:
    if s_.id not in inchart: continue
    if k in ('opt','bar') and len(by_option.get(dd.optcond[0] if dd.optcond else '', [])) > 1:
      extra = '; '.join(l for l in cond_list(dd.cond) if not l.startswith('$option'))
      if extra: lab = lab + ' [if ' + extra + ']'
    a_ = ids[s_.id]; b_ = ids[dd.id] if dd.id in inchart else extnode(dd)
    if k == 'fire':
      t = lab.split(' ',1)[1]
      if t not in fhub:
        fhub[t] = f'f{len(fhub)}'; L.append(f'  {fhub[t]}{{{{"⚙ {mlabel(short(t, pre),70)}"}}}}')
        for tr in by_trig.get(t, []):
          tb = ids[tr.id] if tr.id in inchart else extnode(tr)
          L.append(f'  {fhub[t]} -.-> {tb}')
      if (a_, fhub[t]) not in seen:
        seen.add((a_, fhub[t])); L.append(f'  {a_} -.-> {fhub[t]}')
      continue
    sig=(a_,b_,lab)
    if sig in seen: continue
    seen.add(sig)
    arrow = '-.->' if k=='fire' else '-->'
    L.append(f'  {a_} {arrow}|"{mlabel(lab, 90)}"| {b_}')
  hubs = {}
  for r in rs:
    for k,t in r.fires:
      if t in HUB:
        if t not in hubs:
          hubs[t] = f'h{len(hubs)}'; L.append(f'  {hubs[t]}{{{{"↺ {k} {mlabel(t,60)}"}}}}')
        L.append(f'  {ids[r.id]} -.-> {hubs[t]}')
  ends = [ids[r.id] for r in rs if re.search(r'^\s*(DismissDialog|EndConversation)', r.script, re.M)]
  L.append('  classDef endNode fill:#f9d6d5,stroke:#b03a2e')
  L.append('  classDef startNode fill:#d5f5e3,stroke:#1e8449')
  if ends: L.append('  class ' + ','.join(ends) + ' endNode')
  if starts: L.append('  class ' + ','.join(starts.values()) + ' startNode')
  L.append('```')
  return '\n'.join(L)
def charts(key):
  ch = chunks(key)
  allr = [r for _,l in ch for r in l]
  chartno = {r.id: i+1 for i,(_,l) in enumerate(ch) for r in l}
  out = []
  for i,(title,l) in enumerate(ch):
    pre = common_prefix([r.id for r in l])
    if len(ch) > 1: out.append(f'### Chart {i+1}: {title}\n')
    if pre: out.append(f'_Node names drop the shared prefix `{pre}` (so `{pre}Xyz` shows as `Xyz`)._\n')
    out.append(chart(key, l, chartno, pre) + '\n')
  return '\n'.join(out), len(allr)

LEGEND = ('**How to read the chart:** green rounded boxes are entry points (the game event that starts it). '
          'Boxes are rules.csv events. Solid arrows are player options (the label is the option text). '
          'Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). '
          'Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer\'s section comments.\n')

def toc(key, d):
  o=[]
  for hdr, lst in sections[key]:
    if not lst: o.append(f'- _{hdr}_'); continue
    o.append(f'- **{hdr}**')
    for r in lst:
      first = re.sub(r'\s+',' ', r.text.strip())[:90]
      o.append(f'  - {link(d, r)} · `{r.trig}`' + (f' — "{first}…"' if first else ''))
  dis = [x for k,x in disabled if k==key]
  if dis:
    o.append('\n### Commented-out rules (disabled, not in the game)\n')
    for x in dis: o.append(f'- `{x[0]}` · trigger `{x[1]}`')
  return '\n'.join(o)

def flags(key, d):
  rs = [r for _,lst in sections[key] for r in lst]
  st = collections.defaultdict(lambda: [set(), set()])
  for r in rs:
    for v in VARRE.findall(r.cond):
      if v != '$option': st[v][0].add(r.id)
    for l in setvars(r.script):
      v = re.search(r'\$[\w.]+', l).group(0); st[v][1].add(r.id)
  st = {k:v for k,v in st.items() if k.startswith(('$global','$player','$entity','$market','$person','$faction','$UAF','$uaf')) or v[1]}
  if not st: return '_None._'
  o=['| Variable / flag | Set in | Checked in |','|---|---|---|']
  for v in sorted(st):
    f = lambda ids: ', '.join(link(d, byid[i]) for i in sorted(ids)) or '–'
    o.append(f'| `{v}` | {f(st[v][1])} | {f(st[v][0])} |')
  return '\n'.join(o)

index = ['# UAF quest lines (from `rules.csv`)\n',
 'Generated from the UAF mod\'s `data/campaign/rules.csv` (UAF v0.8.5). Each folder is one quest line; each file is one rule (event) with its trigger, conditions, flags, text, images and options. Each folder\'s README has a Mermaid flow chart (renders on GitHub and in Obsidian).\n',
 'Grouping follows the developer\'s section comments in rules.csv. Option availability comes from the `SetEnabled` / `SetStoryOption` / `SetTooltip` rules that target each option. Options that point to "no rule in rules.csv" are handled by the mod\'s Java code.\n',
 '| Quest line | Parts | Events |', '|---|---|---|']
for qi,(qs,qt,parts) in enumerate(Q):
  qd = os.path.join(OUT, qs); os.makedirs(qd, exist_ok=True)
  total = 0
  if parts[0][0] is None:
    key=(qi,0); ch,n = charts(key); total=n
    open(os.path.join(qd,'README.md'),'w',encoding='utf-8').write(
      f'# {qt}\n\n_[All quest lines](../README.md)_\n\n## Flow chart\n\n{LEGEND}\n{ch}\n\n## Events\n\n{toc(key,qd)}\n\n## Flags and variables\n\n{flags(key,qd)}\n')
    index.append(f'| [{qt}]({qs}/README.md) | 1 | {n} |')
  else:
    plines=[]
    for pi,(ps,pt,_) in enumerate(parts):
      key=(qi,pi); pd=os.path.join(qd,ps); ch,n=charts(key); total+=n
      open(os.path.join(pd,'README.md'),'w',encoding='utf-8').write(
        f'# {qt}: {pt}\n\n_[{qt}](../README.md) · [All quest lines](../../README.md)_\n\n## Flow chart\n\n{LEGEND}\n{ch}\n\n## Events\n\n{toc(key,pd)}\n\n## Flags and variables\n\n{flags(key,pd)}\n')
      plines.append(f'- [{pt}]({ps}/README.md) ({n} events)')
    open(os.path.join(qd,'README.md'),'w',encoding='utf-8').write(
      f'# {qt}\n\n_[All quest lines](../README.md)_\n\nThis quest line is split into parts; each part has its own flow chart.\n\n' + '\n'.join(plines) + '\n')
    index.append(f'| [{qt}]({qs}/README.md) | {len(parts)} | {total} |')
index.append(f'\nTotal: {len(rules)} events, {len(disabled)} commented-out rules listed but not given files.\n')
open(os.path.join(OUT,'README.md'),'w',encoding='utf-8').write('\n'.join(index))
print(len(rules), len(edges), len(disabled))
