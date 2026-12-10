# Alexandra: conversations, missions, Persephone, rep rewards: Max rep reward: Cherry Vanguard

_[Alexandra: conversations, missions, Persephone, rep rewards](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFAlexandraClaimMaxRep` (so `UAFAlexandraClaimMaxRepXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["Ind"]
  n1["Resp"]
  n2["RespB"]
  n3["DisableifNeeded"]
  n4["RespBuy"]
  n5["RespCancel"]
  s0(["▶ Trigger: UAF_PopulateVNSector"])
  s0 --> n0
  n0 -->|"Ask about the XXL-Class Hyper Freighter"| n1
  n1 -->|"Continue"| n2
  n2 -->|"Buy it for $global.uafg_price credits"| n4
  n2 -->|"#quot;Maybe next time.#quot;"| n5
  f0{{"⚙ UAFCheckAlexandraMaxRepBuyDisable"}}
  f0 -.-> n3
  n2 -.-> f0
  h0{{"↺ FireAll UAF_PopulateVNSector"}}
  n4 -.-> h0
  n5 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0 startNode
```


## Events

- **Alexandra max rep reward - Cherry Vanguard**
  - [UAFAlexandraClaimMaxRepInd](UAFAlexandraClaimMaxRepInd.md) · `UAF_PopulateVNSector`
  - [UAFAlexandraClaimMaxRepResp](UAFAlexandraClaimMaxRepResp.md) · `DialogOptionSelected` — ""Hey. I've got something that you're going to want to look at. It'll probably make your li…"
  - [UAFAlexandraClaimMaxRepRespB](UAFAlexandraClaimMaxRepRespB.md) · `DialogOptionSelected` — ""This is a Cherry Vanguard-class freighter. It will move anything, anywhere. Trust me, you…"
  - [UAFAlexandraClaimMaxRepDisableifNeeded](UAFAlexandraClaimMaxRepDisableifNeeded.md) · `UAFCheckAlexandraMaxRepBuyDisable`
  - [UAFAlexandraClaimMaxRepRespBuy](UAFAlexandraClaimMaxRepRespBuy.md) · `DialogOptionSelected`
  - [UAFAlexandraClaimMaxRepRespCancel](UAFAlexandraClaimMaxRepRespCancel.md) · `DialogOptionSelected`
- _END Alexandra rep rewards_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.uafg_price` | – | [UAFAlexandraClaimMaxRepDisableifNeeded](UAFAlexandraClaimMaxRepDisableifNeeded.md) |
| `$player.UAFAlexandraClaimMaxRep` | [UAFAlexandraClaimMaxRepRespBuy](UAFAlexandraClaimMaxRepRespBuy.md) | [UAFAlexandraClaimMaxRepInd](UAFAlexandraClaimMaxRepInd.md), [UAFAlexandraClaimMaxRepResp](UAFAlexandraClaimMaxRepResp.md) |
| `$player.credits` | – | [UAFAlexandraClaimMaxRepDisableifNeeded](UAFAlexandraClaimMaxRepDisableifNeeded.md) |
