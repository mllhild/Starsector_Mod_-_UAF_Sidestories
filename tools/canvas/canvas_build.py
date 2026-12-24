import json, sys, hashlib
laid, existing, out = sys.argv[1:4]
parts = json.load(open(laid, encoding='utf-8'))
base = json.load(open(existing, encoding='utf-8'))
def hid(s): return hashlib.sha1(s.encode()).hexdigest()[:16]
nodes = list(base['nodes']); edges = list(base['edges'])
taken = {n['id'] for n in nodes}
legend = ("# UAF dialogue flow (all quest lines)\n"
  "Generated from UAF v0.8.5 `rules.csv` (0.8.5b has the same file). Each box links to its event file in `uaf-compendium/quests/`.\n\n"
  "- Green: entry point (game trigger + the conditions that must be true)\n"
  "- Plain boxes: events (rules). Arrow labels are the option text the player picks\n"
  "- Cyan ⚙: script call (FireBest/FireAll) that runs one of the rules below it without a player choice\n"
  "- Purple ↺: shared menu trigger (e.g. PopulateOptions re-shows the menu)\n"
  "- Red: closes the dialog\n"
  "- Arrows that leave a group jump to another quest line or part\n\n"
  "Rows top to bottom: one quest line per row, its parts left to right.")
nodes.append(dict(id=hid('legend'), type='text', text=legend, x=-1400, y=-900, width=620, height=520, color='2'))
GAP_X, GAP_Y, PAD, TOP = 300, 500, 60, 90
y = 0; nid = {}
qcolors = ['1','2','3','4','5','6']
by_q = {}
for p in parts: by_q.setdefault(p['qi'], []).append(p)
for qi in sorted(by_q):
  ps = by_q[qi]; x = 0; rowh = 0
  qx0, qy0 = -PAD*2, y
  for p in ps:
    gx, gy = x, y + TOP
    gw, gh = int(p['width']) + 2*PAD, int(p['height']) + PAD + TOP
    label = p['title'] if len(ps) == 1 or not p['part'] else p['part']
    nodes.append(dict(id=hid('group:'+str(p['key'])), type='group', label=label, x=gx, y=gy, width=gw, height=gh))
    for n in p['nodes']:
      cid = hid('node:'+n['id']); nid[n['id']] = cid
      px, py = p['pos'][n['id']]
      d = dict(id=cid, type='text', text=n['text'], x=gx+PAD+px, y=gy+TOP+py, width=n['w'], height=n['h'])
      if n.get('color'): d['color'] = n['color']
      nodes.append(d)
    x += gw + GAP_X; rowh = max(rowh, gh + TOP)
  if len(ps) > 1:
    nodes.append(dict(id=hid('qgroup:'+str(qi)), type='group', label=ps[0]['title'], x=qx0+PAD, y=qy0, width=x-GAP_X+PAD, height=rowh+PAD,
                      color=qcolors[qi % 6]))
  y += rowh + GAP_Y
n_e = 0
for p in parts:
  for i,e in enumerate(p['edges']):
    if e['s'] not in nid or e['t'] not in nid: continue
    d = dict(id=hid(f'edge:{p["key"]}:{i}:{e["s"]}:{e["t"]}'), fromNode=nid[e['s']], fromSide='bottom', toNode=nid[e['t']], toSide='top')
    if e['label']: d['label'] = e['label']
    if e['kind'] == 'fire': d['color'] = '5'
    edges.append(d); n_e += 1
# keep groups first so they render behind nodes
nodes.sort(key=lambda n: 0 if n.get('type') == 'group' else 1)
json.dump(dict(nodes=nodes, edges=edges), open(out,'w',encoding='utf-8'), ensure_ascii=False, indent='\t')
print(len(nodes), n_e, y)
