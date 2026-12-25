"""Checks data/fleets against the installed game: file names, variant ids and deployment points.

Usage, from the mod folder: python tools/check_fleets.py ["path to the Starsector folder"] [--write]
--write puts the real total into each file's "dp" line. Nothing else in the files is touched.
"""
import csv, glob, json, os, re, sys

SIZES = [15, 30, 45, 75, 120, 195]  # keep these three the same as in FleetLibrary.java
TYPES = ['mixed', 'battleship line', 'scout', 'carrier', 'assault']
BEHAVIOURS = ['reckless', 'aggressive', 'standard', 'timid']
OFFICERS = ['human', 'ai_core', 'neuko_core']
GAME = 'C:/Users/mllhild/Desktop/Fractal Softworks/Starsector985rc9'


def read(path):
    """The game's JSON allows # comments and trailing commas."""
    with open(path, encoding='utf-8', errors='replace') as f:
        return re.sub(r'#.*', '', f.read())


def field(text, key):
    m = re.search(r'"%s"\s*:\s*"?([^",}\s]+)' % key, text)
    return m.group(1) if m else None


def variants(game):
    """Variant id -> deployment points, for the base game and the UAF mod."""
    dp, result = {}, {}
    roots = [game + '/starsector-core/data', game + '/mods/UAF/data']
    for root in roots:
        with open(root + '/hulls/ship_data.csv', encoding='utf-8', errors='replace', newline='') as f:
            for r in csv.DictReader(f):
                if r['id'] and r['supplies/rec']: dp[r['id']] = float(r['supplies/rec'])
    for root in roots:
        for path in glob.glob(root + '/hulls/**/*.skin', recursive=True):
            t = read(path)
            own = field(t, 'suppliesToRecover')
            dp[field(t, 'skinHullId')] = float(own) if own else dp.get(field(t, 'baseHullId'))
    for root in roots:
        for path in glob.glob(root + '/variants/**/*.variant', recursive=True):
            t = read(path)
            result[field(t, 'variantId')] = dp.get(field(t, 'hullId'))
    return result


def check(folder, known, write):
    errors, count = [], 0
    for path in sorted(glob.glob(folder + '/*/*.json')):
        name = os.path.relpath(path, folder).replace(os.sep, '/')
        count += 1
        m = re.fullmatch(r'(\d+)dp - (.+) - (\w+)\.json', os.path.basename(path))
        if not m or int(m[1]) not in SIZES or m[2] not in TYPES or m[3] not in BEHAVIOURS:
            errors.append(name + ': the mod will not find this name')
            continue
        try:
            fleet = json.loads(re.sub(r',(\s*[}\]])', r'\1', read(path)))
            ships, officers = fleet['ships'], fleet['officers']
        except (ValueError, KeyError) as e:
            errors.append('%s: %s' % (name, e))
            continue
        total, number = 0, 0
        for s in ships:
            n = s.get('count', 1)
            number += n
            if known.get(s['variant']) is None: errors.append('%s: no variant %s' % (name, s['variant']))
            else: total += n * known[s['variant']]
        if officers.get('type') not in OFFICERS: errors.append('%s: officer type %s' % (name, officers.get('type')))
        if officers.get('count', 1) > number: errors.append(name + ': more officers than ships')
        if number > 30: errors.append(name + ': more than 30 ships')
        if abs(total - int(m[1])) > max(3, 0.1 * int(m[1])): errors.append('%s: really %g DP' % (name, total))
        if fleet.get('dp') != total:
            if write:
                with open(path, encoding='utf-8', newline='') as f: raw = f.read()
                with open(path, 'w', encoding='utf-8', newline='') as f: f.write(re.sub(r'"dp"\s*:\s*[\d.]+', '"dp": %g' % total, raw, count=1))
            else: errors.append('%s: "dp" says %s, the ships add up to %g (--write fixes this)' % (name, fleet.get('dp'), total))
    return errors, count


if __name__ == '__main__':
    args = [a for a in sys.argv[1:] if a != '--write']
    here = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    errors, count = check(here + '/data/fleets', variants(args[0] if args else GAME), '--write' in sys.argv)
    print('\n'.join(errors) or 'Fleets OK: %d files' % count)
    sys.exit(1 if errors else 0)
