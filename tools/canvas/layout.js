const ELK = require('elkjs/lib/elk.bundled.js'); const fs = require('fs');
const parts = JSON.parse(fs.readFileSync(process.argv[2], 'utf8'));
const elk = new ELK();
(async () => {
  for (const p of parts) {
    const ids = new Set(p.nodes.map(n => n.id));
    const g = { id: 'root', layoutOptions: {
        'elk.algorithm': 'layered', 'elk.direction': 'DOWN',
        'elk.layered.spacing.nodeNodeBetweenLayers': '90', 'elk.spacing.nodeNode': '50',
        'elk.layered.spacing.edgeNodeBetweenLayers': '30', 'elk.edgeLabels.inline': 'true',
        'elk.layered.nodePlacement.strategy': 'BRANDES_KOEPF', 'elk.separateConnectedComponents': 'true',
        'elk.spacing.componentComponent': '120' },
      children: p.nodes.map(n => ({ id: n.id, width: n.w, height: n.h })),
      edges: p.edges.filter(e => ids.has(e.s) && ids.has(e.t)).map((e, i) => ({ id: 'e' + i, sources: [e.s], targets: [e.t],
        labels: e.label ? [{ text: e.label, width: Math.min(300, e.label.length * 7), height: 20 * Math.ceil(e.label.length * 7 / 300) }] : [] })) };
    const r = await elk.layout(g);
    p.pos = {}; for (const c of r.children) p.pos[c.id] = [Math.round(c.x), Math.round(c.y)];
    p.width = r.width; p.height = r.height;
  }
  fs.writeFileSync(process.argv[3], JSON.stringify(parts));
  console.log('ok', parts.map(p => `${p.width}x${p.height}`).join(' '));
})();
