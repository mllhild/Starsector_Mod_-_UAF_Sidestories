# Build the per-part graph for the Obsidian canvas from gen.py's data (dumps JSON for ELK layout)
import runpy, sys, json, re, collections
src, settings, tmpout, outjson = sys.argv[1:5]
sys.argv = ['gen.py', src, settings, tmpout]
g = runpy.run_path(__import__('os').path.join(__import__('os').path.dirname(__file__), '..', 'gen_uaf_quests.py'))
Q, sections, edges, by_trig, HUB, partname, cond_list, short, common_prefix, incoming = [g[k] for k in
  ('Q','sections','edges','by_trig','HUB','partname','cond_list','short','common_prefix','incoming')]
import textwrap
def wrap(t, w=46): return '\n'.join(textwrap.fill(l, w) for l in t.split('\n'))
def size(text, minw=260):
  ls = text.split('\n'); w = max(minw, min(560, max(len(l) for l in ls)*8 + 40))
  return w, 26*len(ls) + 34
parts = []
gid = {}
for qi,(qs,qt,pl) in enumerate(Q):
  for pi,(ps,pt,_) in enumerate(pl):
    key=(qi,pi); rs=[r for _,l in sections[key] for r in l]
    nodes=[]; ed=[]
    for r in rs:
      ends = bool(re.search(r'^\s*(DismissDialog|EndConversation)', r.script, re.M))
      t = f'[{r.id}]({r.id}.md)'
      w,h = size(r.id + '    ')
      nodes.append(dict(id=r.id, text=t, w=w, h=h, color='1' if ends else None))
      inc = incoming.get(r.id, [])
      if not inc:
        cl = [l for l in cond_list(r.cond) if not l.startswith('$option')]
        if r.trig == 'DialogOptionSelected':
          head = '▶ Option added by Java code: ' + (r.optcond[0] if r.optcond else '?')
        else: head = '▶ Trigger: ' + r.trig
        txt = head + ('\n' + '\n'.join(wrap(c) for c in cl) if cl else '')
        sid = 'start:' + r.id; w,h = size(txt)
        nodes.append(dict(id=sid, text=txt, w=w, h=h, color='4'))
        ed.append(dict(s=sid, t=r.id, label='', kind='start'))
    fh = {}
    for s_,dd,lab,k in edges:
      if s_.key != key: continue
      if k == 'fire':
        t = lab.split(' ',1)[1]; hid = f'fire:{key}:{t}'
        if t not in fh:
          fh[t]=hid; txt='⚙ ' + lab.split(' ',1)[0] + ' ' + t; w,h=size(wrap(txt,60))
          nodes.append(dict(id=hid, text=wrap(txt,60), w=w, h=h, color='5'))
          for tr in by_trig.get(t, []):
            ed.append(dict(s=hid, t=tr.id, label='', kind='fire'))
        ed.append(dict(s=s_.id, t=hid, label='', kind='fire'))
      else:
        if k in ('opt','bar') and len(g['by_option'].get(dd.optcond[0] if dd.optcond else '', [])) > 1:
          extra = '; '.join(l for l in cond_list(dd.cond) if not l.startswith('$option'))
          if extra: lab = lab + ' [if ' + extra + ']'
        ed.append(dict(s=s_.id, t=dd.id, label=lab[:140], kind='opt'))
    hubs = {}
    for r in rs:
      for k,t in r.fires:
        if t in HUB:
          hid = f'hub:{key}:{t}'
          if t not in hubs:
            hubs[t]=hid; txt=f'↺ {k} {t}'; w,h=size(txt, 200)
            nodes.append(dict(id=hid, text=txt, w=w, h=h, color='6'))
          ed.append(dict(s=r.id, t=hid, label='', kind='fire'))
    # dedupe
    seen=set(); ed2=[]
    for e in ed:
      sig=(e['s'],e['t'],e['label'])
      if sig in seen: continue
      seen.add(sig); ed2.append(e)
    parts.append(dict(key=[qi,pi], qi=qi, title=qt, part=pt, nodes=nodes, edges=ed2))
json.dump(parts, open(outjson,'w'), ensure_ascii=False)
print(len(parts), sum(len(p['nodes']) for p in parts), sum(len(p['edges']) for p in parts))
