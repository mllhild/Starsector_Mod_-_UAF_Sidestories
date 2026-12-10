# Queen Aeria and Roboqueen: Max rep rewards (Queen, Novaeria) and Neuko core exchange

_[Queen Aeria and Roboqueen](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

```mermaid
flowchart TD
  n0["UAFQueenClaimMaxRepInd"]
  n1["UAFQueenClaimMaxRepResp"]
  n2["UAFQueenClaimMaxRepRespB"]
  n3["UAFQueenClaimMaxRepDisableifNeeded"]
  n4["UAFQueenClaimMaxRepRespBuy"]
  n5["UAFQueenClaimMaxRepRespCancel"]
  n6["UAFQueenClaimMaxRepInd2"]
  n7["UAFQueenClaimMaxRepResp2"]
  n8["UAFQueenClaimMaxRepRespB2"]
  n9["UAFQueenClaimMaxRepDisableifNeeded2"]
  n10["UAFQueenClaimMaxRepDisableifNeeded2SP"]
  n11["UAFQueenClaimMaxRepRespBuy2"]
  n12["UAFQueenClaimMaxRepRespCancel2"]
  n13["UAFRoboQueenClaimMaxRepInd"]
  n14["UAFRoboQueenClaimMaxRepResp"]
  n15["UAFRoboQueenClaimMaxRepRespB"]
  n16["UAFRoboQueenClaimMaxRepDisableifNeeded"]
  n17["UAFRoboQueenClaimMaxRepRespBuy"]
  n18["UAFRoboQueenClaimMaxRepRespCancel"]
  n19["UAFRoboQueenClaimMaxRepInd2"]
  n20["UAFRoboQueenClaimMaxRepResp2"]
  n21["UAFRoboQueenClaimMaxRepRespB2"]
  n22["UAFRoboQueenClaimMaxRepDisableifNeeded2"]
  n23["UAFRoboQueenClaimMaxRepDisableifNeeded2SP"]
  n24["UAFRoboQueenClaimMaxRepRespBuy2"]
  n25["UAFRoboQueenClaimMaxRepRespCancel2"]
  n26["UAFRoboQueen_turnInOption"]
  n27["UAFRoboQueen_disableTurnInOption"]
  n28["UAFRoboQueen_turnInOptionSelGeneric"]
  n29["UAFRoboQueen_playerHasOption"]
  n30["UAFRoboQueen_neverMindOption"]
  n31["UAFRoboQueen_neverMindOptionSelected"]
  n32["UAFRoboQueen_turnInOptionSelected"]
  n33["UAFRoboQueen_turnInResponseDefault"]
  s0(["▶ Trigger: UAF_PopulateVNSector"])
  s0 --> n0
  s0 --> n6
  s0 --> n13
  s0 --> n19
  s1(["▶ Trigger: PopulateOptions"])
  s1 --> n26
  s2(["▶ Trigger: NeukoCoreExchanged"])
  s2 --> n33
  n0 -->|"Claim the end-game reward"| n1
  n1 -->|"#quot;Continue.#quot;"| n2
  n2 -->|"Buy it for $global.uafg_price credits"| n4
  n2 -->|"#quot;Maybe next time.#quot;"| n5
  f0{{"⚙ UAFCheckQueenMaxRepBuyDisable"}}
  f0 -.-> n3
  n2 -.-> f0
  n6 -->|"Claim a special ship"| n7
  n7 -->|"#quot;...#quot;"| n8
  n8 -->|"Buy it for $global.uafg_price credits and 3 story points."| n11
  n8 -->|"#quot;Maybe next time.#quot;"| n12
  f1{{"⚙ UAFCheckQueenMaxRepBuyDisable2"}}
  f1 -.-> n9
  f1 -.-> n10
  n8 -.-> f1
  n13 -->|"Claim the end-game reward"| n14
  n14 -->|"#quot;Continue#quot;"| n15
  n15 -->|"Buy it for $global.uafg_price credits."| n17
  n15 -->|"#quot;Maybe next time.#quot;"| n18
  f2{{"⚙ UAFCheckRoboQueenMaxRepBuyDisable"}}
  f2 -.-> n16
  n15 -.-> f2
  n19 -->|"Ask about the Assault Battleship"| n20
  n20 -->|"#quot;Continue.#quot;"| n21
  n21 -->|"Buy it for $global.uafg_price credits and 3 story points."| n24
  n21 -->|"#quot;Understood, don't be a stranger - starfarer.#quot;"| n25
  f3{{"⚙ UAFCheckRoboQueenMaxRepBuyDisable2"}}
  f3 -.-> n22
  f3 -.-> n23
  n21 -.-> f3
  n26 -->|"Neuko Core Exchange"| n28
  f4{{"⚙ DisableNeukoCoreExchangeOptionIfNeeded"}}
  f4 -.-> n27
  n26 -.-> f4
  f5{{"⚙ PopulateNeukoCoreExchangeOptions"}}
  f5 -.-> n29
  f5 -.-> n30
  n28 -.-> f5
  n29 -->|"Select standard AI Core to Exchange"| n32
  n30 -->|"#quot;I don't actually have any.#quot;"| n31
  h0{{"↺ FireAll UAF_PopulateVNSector"}}
  n4 -.-> h0
  n5 -.-> h0
  n11 -.-> h0
  n12 -.-> h0
  n17 -.-> h0
  n18 -.-> h0
  n24 -.-> h0
  n25 -.-> h0
  h1{{"↺ FireAll PopulateOptions"}}
  n31 -.-> h1
  n33 -.-> h1
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2 startNode
```


## Events

- **Queen Max Rep**
  - [UAFQueenClaimMaxRepInd](UAFQueenClaimMaxRepInd.md) · `UAF_PopulateVNSector`
  - [UAFQueenClaimMaxRepResp](UAFQueenClaimMaxRepResp.md) · `DialogOptionSelected` — ""Congratulations, starfarer. You have earned my trust. I'm sure you have a lot of question…"
  - [UAFQueenClaimMaxRepRespB](UAFQueenClaimMaxRepRespB.md) · `DialogOptionSelected` — ""May I present to you, the Solvernia class dreadnought. The crown jewel of our navy. I'm o…"
  - [UAFQueenClaimMaxRepDisableifNeeded](UAFQueenClaimMaxRepDisableifNeeded.md) · `UAFCheckQueenMaxRepBuyDisable`
  - [UAFQueenClaimMaxRepRespBuy](UAFQueenClaimMaxRepRespBuy.md) · `DialogOptionSelected`
  - [UAFQueenClaimMaxRepRespCancel](UAFQueenClaimMaxRepRespCancel.md) · `DialogOptionSelected`
- **Queen Max Rep 75**
  - [UAFQueenClaimMaxRepInd2](UAFQueenClaimMaxRepInd2.md) · `UAF_PopulateVNSector`
  - [UAFQueenClaimMaxRepResp2](UAFQueenClaimMaxRepResp2.md) · `DialogOptionSelected` — "Aeria notices you as you enter her office, barely lit by moonlight since the curtains were…"
  - [UAFQueenClaimMaxRepRespB2](UAFQueenClaimMaxRepRespB2.md) · `DialogOptionSelected` — ""My apologies, Captain $playerName. I was... distracted by something. May I have your atte…"
  - [UAFQueenClaimMaxRepDisableifNeeded2](UAFQueenClaimMaxRepDisableifNeeded2.md) · `UAFCheckQueenMaxRepBuyDisable2`
  - [UAFQueenClaimMaxRepDisableifNeeded2SP](UAFQueenClaimMaxRepDisableifNeeded2SP.md) · `UAFCheckQueenMaxRepBuyDisable2`
  - [UAFQueenClaimMaxRepRespBuy2](UAFQueenClaimMaxRepRespBuy2.md) · `DialogOptionSelected`
  - [UAFQueenClaimMaxRepRespCancel2](UAFQueenClaimMaxRepRespCancel2.md) · `DialogOptionSelected`
- **Roboqueen max rep - Novaeria**
  - [UAFRoboQueenClaimMaxRepInd](UAFRoboQueenClaimMaxRepInd.md) · `UAF_PopulateVNSector`
  - [UAFRoboQueenClaimMaxRepResp](UAFRoboQueenClaimMaxRepResp.md) · `DialogOptionSelected` — ""Hello $playerName, I would like to extend my congratulations to you for achieving maximum…"
  - [UAFRoboQueenClaimMaxRepRespB](UAFRoboQueenClaimMaxRepRespB.md) · `DialogOptionSelected` — ""The Novaeria-class Command Dreadnought, there's nothing like it anywhere in the Sector. I…"
  - [UAFRoboQueenClaimMaxRepDisableifNeeded](UAFRoboQueenClaimMaxRepDisableifNeeded.md) · `UAFCheckRoboQueenMaxRepBuyDisable`
  - [UAFRoboQueenClaimMaxRepRespBuy](UAFRoboQueenClaimMaxRepRespBuy.md) · `DialogOptionSelected`
  - [UAFRoboQueenClaimMaxRepRespCancel](UAFRoboQueenClaimMaxRepRespCancel.md) · `DialogOptionSelected`
  - [UAFRoboQueenClaimMaxRepInd2](UAFRoboQueenClaimMaxRepInd2.md) · `UAF_PopulateVNSector`
  - [UAFRoboQueenClaimMaxRepResp2](UAFRoboQueenClaimMaxRepResp2.md) · `DialogOptionSelected` — ""I see you've taken interest on our prototype assault battleship. It is an exquisite model…"
  - [UAFRoboQueenClaimMaxRepRespB2](UAFRoboQueenClaimMaxRepRespB2.md) · `DialogOptionSelected` — "She then floats downward elegantly until her feet touches the floor and walks towards you,…"
  - [UAFRoboQueenClaimMaxRepDisableifNeeded2](UAFRoboQueenClaimMaxRepDisableifNeeded2.md) · `UAFCheckRoboQueenMaxRepBuyDisable2`
  - [UAFRoboQueenClaimMaxRepDisableifNeeded2SP](UAFRoboQueenClaimMaxRepDisableifNeeded2SP.md) · `UAFCheckRoboQueenMaxRepBuyDisable2`
  - [UAFRoboQueenClaimMaxRepRespBuy2](UAFRoboQueenClaimMaxRepRespBuy2.md) · `DialogOptionSelected`
  - [UAFRoboQueenClaimMaxRepRespCancel2](UAFRoboQueenClaimMaxRepRespCancel2.md) · `DialogOptionSelected`
- **Neuko Core Exchange**
  - [UAFRoboQueen_turnInOption](UAFRoboQueen_turnInOption.md) · `PopulateOptions`
  - [UAFRoboQueen_disableTurnInOption](UAFRoboQueen_disableTurnInOption.md) · `DisableNeukoCoreExchangeOptionIfNeeded`
  - [UAFRoboQueen_turnInOptionSelGeneric](UAFRoboQueen_turnInOptionSelGeneric.md) · `DialogOptionSelected` — ""We trade Neuko Cores for the sector's standard AI cores."…"
  - [UAFRoboQueen_playerHasOption](UAFRoboQueen_playerHasOption.md) · `PopulateNeukoCoreExchangeOptions`
  - [UAFRoboQueen_neverMindOption](UAFRoboQueen_neverMindOption.md) · `PopulateNeukoCoreExchangeOptions`
  - [UAFRoboQueen_neverMindOptionSelected](UAFRoboQueen_neverMindOptionSelected.md) · `DialogOptionSelected` — ""Understandable."…"
  - [UAFRoboQueen_turnInOptionSelected](UAFRoboQueen_turnInOptionSelected.md) · `DialogOptionSelected`
  - [UAFRoboQueen_turnInResponseDefault](UAFRoboQueen_turnInResponseDefault.md) · `NeukoCoreExchanged` — ""Transaction complete. Take a good care of those Neuko Cores, starfarer."…"
- _END Roboqueen_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.SolverniaShipGET` | [UAFQueenClaimMaxRepRespBuy](UAFQueenClaimMaxRepRespBuy.md) | – |
| `$global.uafg_price` | – | [UAFQueenClaimMaxRepDisableifNeeded](UAFQueenClaimMaxRepDisableifNeeded.md), [UAFQueenClaimMaxRepDisableifNeeded2](UAFQueenClaimMaxRepDisableifNeeded2.md), [UAFRoboQueenClaimMaxRepDisableifNeeded](UAFRoboQueenClaimMaxRepDisableifNeeded.md), [UAFRoboQueenClaimMaxRepDisableifNeeded2](UAFRoboQueenClaimMaxRepDisableifNeeded2.md) |
| `$player.UAFQueenClaimMaxRep` | [UAFQueenClaimMaxRepRespBuy](UAFQueenClaimMaxRepRespBuy.md) | [UAFQueenClaimMaxRepInd](UAFQueenClaimMaxRepInd.md), [UAFQueenClaimMaxRepResp](UAFQueenClaimMaxRepResp.md) |
| `$player.UAFQueenClaimMaxRep2` | [UAFQueenClaimMaxRepRespBuy2](UAFQueenClaimMaxRepRespBuy2.md) | [UAFQueenClaimMaxRepInd2](UAFQueenClaimMaxRepInd2.md), [UAFQueenClaimMaxRepResp2](UAFQueenClaimMaxRepResp2.md) |
| `$player.UAFRoboQueenClaimMaxRep` | [UAFRoboQueenClaimMaxRepRespBuy](UAFRoboQueenClaimMaxRepRespBuy.md) | [UAFRoboQueenClaimMaxRepInd](UAFRoboQueenClaimMaxRepInd.md), [UAFRoboQueenClaimMaxRepResp](UAFRoboQueenClaimMaxRepResp.md) |
| `$player.UAFRoboQueenClaimMaxRep2` | [UAFRoboQueenClaimMaxRepRespBuy2](UAFRoboQueenClaimMaxRepRespBuy2.md) | [UAFRoboQueenClaimMaxRepInd2](UAFRoboQueenClaimMaxRepInd2.md), [UAFRoboQueenClaimMaxRepResp2](UAFRoboQueenClaimMaxRepResp2.md) |
| `$player.credits` | – | [UAFQueenClaimMaxRepDisableifNeeded](UAFQueenClaimMaxRepDisableifNeeded.md), [UAFQueenClaimMaxRepDisableifNeeded2](UAFQueenClaimMaxRepDisableifNeeded2.md), [UAFRoboQueenClaimMaxRepDisableifNeeded](UAFRoboQueenClaimMaxRepDisableifNeeded.md), [UAFRoboQueenClaimMaxRepDisableifNeeded2](UAFRoboQueenClaimMaxRepDisableifNeeded2.md) |
