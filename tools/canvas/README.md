# Rebuild the unified UAF dialogue canvas

1. `python tools/canvas/canvas_graph.py <rules.csv> <settings.json> <tmp dir> graph.json`
2. `npm i elkjs` then `node tools/canvas/layout.js graph.json laid.json` (ELK layered layout per quest part)
3. `python tools/canvas/canvas_build.py laid.json <existing .canvas> <output .canvas>` (keeps the existing canvas's own nodes)
