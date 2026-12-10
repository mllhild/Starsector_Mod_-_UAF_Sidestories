# Market flavour text and VNSector framework

_[All quest lines](../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `flavorText` (so `flavorTextXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["MarketAvroria"]
  n1["MarketLunamun"]
  n2["MarketVermilionPort"]
  n3["MarketEntiaris"]
  n4["MarketNur"]
  n5["Nova"]
  n6["Favonius"]
  n7["Ganchab"]
  n8["LosScrapyard"]
  n9["Lanun"]
  n10["UAF_VNSectorMenu"]
  n11["UAF_VNSectorDisableInteractions"]
  n12["UAF_VNSectorHaveYouHeardReply"]
  s0(["▶ Trigger: TradePanelFlavorText"])
  s0 --> n0
  s0 --> n1
  s0 --> n2
  s0 --> n3
  s0 --> n4
  s0 --> n5
  s0 --> n6
  s0 --> n7
  s0 --> n8
  s0 --> n9
  s1(["▶ Option added by Java code: UAF_VNS_Setup"])
  s1 --> n10
  s2(["▶ Trigger: UAF_PopulateVNSector"])
  s2 --> n11
  x0>"↗ VNSectorChatInd<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  x0 -->|"‹Chat›"| n12
  h0{{"↺ FireAll UAF_PopulateVNSector"}}
  n10 -.-> h0
  h1{{"↺ FireAll PopulateOptions"}}
  n12 -.-> h1
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2 startNode
```


## Events

- **UAF Market Text**
  - [flavorTextMarketAvroria](flavorTextMarketAvroria.md) · `TradePanelFlavorText`
  - [flavorTextMarketLunamun](flavorTextMarketLunamun.md) · `TradePanelFlavorText`
  - [flavorTextMarketVermilionPort](flavorTextMarketVermilionPort.md) · `TradePanelFlavorText`
  - [flavorTextMarketEntiaris](flavorTextMarketEntiaris.md) · `TradePanelFlavorText`
  - [flavorTextMarketNur](flavorTextMarketNur.md) · `TradePanelFlavorText`
  - [flavorTextNova](flavorTextNova.md) · `TradePanelFlavorText`
  - [flavorTextFavonius](flavorTextFavonius.md) · `TradePanelFlavorText`
  - [flavorTextGanchab](flavorTextGanchab.md) · `TradePanelFlavorText`
  - [flavorTextLosScrapyard](flavorTextLosScrapyard.md) · `TradePanelFlavorText`
  - [flavorTextLanun](flavorTextLanun.md) · `TradePanelFlavorText`
- _UAF Market Text END_
- **Stand alone VNSector Framework - no need to rely on anything!**
  - [UAF_VNSectorMenu](UAF_VNSectorMenu.md) · `DialogOptionSelected`
  - [UAF_VNSectorDisableInteractions](UAF_VNSectorDisableInteractions.md) · `UAF_PopulateVNSector`
  - [UAF_VNSectorHaveYouHeardReply](UAF_VNSectorHaveYouHeardReply.md) · `DialogOptionSelected` — "$name wonders what to say, but has come up with nothing. OR $name gives a blank stare. OR …"
- _END VNSector Standalone for UAF_
- _The queen spreads her wings towards home._

### Commented-out rules (disabled, not in the game)

- `#UAF_VNSectorDiscuss` · trigger `PopulateOptions`
- `#UAF_VNSectorHaveYouHeard` · trigger `UAF_PopulateVNSector`
- `#UAF_VNSectorDiscussionOption` · trigger `UAF_PopulateVNSector`
- `#UAF_VNSectorCompliment` · trigger `UAF_PopulateVNSector`
- `#UAF_VNSectorInsult` · trigger `UAF_PopulateVNSector`
- `#UAF_VNSectorCancelOut` · trigger `UAF_PopulateVNSector`
- `#UAF_VNSectorChatter` · trigger `DialogOptionSelected`
- `#UAF_VNSectorDiscussionReply` · trigger `DialogOptionSelected`
- `#UAF_VNSectorComplimentReply` · trigger `DialogOptionSelected`
- `#UAF_VNSectorInsultReply` · trigger `DialogOptionSelected`
- `#UAF_VNSectorCancel` · trigger `DialogOptionSelected`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$UAF_VNS_Interacted` | – | [UAF_VNSectorDisableInteractions](UAF_VNSectorDisableInteractions.md) |
| `$global.tradePanelMode` | – | [flavorTextFavonius](flavorTextFavonius.md), [flavorTextGanchab](flavorTextGanchab.md), [flavorTextLanun](flavorTextLanun.md), [flavorTextLosScrapyard](flavorTextLosScrapyard.md), [flavorTextMarketAvroria](flavorTextMarketAvroria.md), [flavorTextMarketEntiaris](flavorTextMarketEntiaris.md), [flavorTextMarketLunamun](flavorTextMarketLunamun.md), [flavorTextMarketNur](flavorTextMarketNur.md), [flavorTextMarketVermilionPort](flavorTextMarketVermilionPort.md), [flavorTextNova](flavorTextNova.md) |
