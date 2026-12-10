# Alexandra: conversations, missions, Persephone, rep rewards: Conversation and tutorial delivery mission

_[Alexandra: conversations, missions, Persephone, rep rewards](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFAlexandra` (so `UAFAlexandraXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFDefaultAlexandraGate"]
  n1["UAFDefaultAlexandraFirstGreeting"]
  n2["MiningAsk"]
  n3["UAFDefaultAlexandraGreeting"]
  n4["ChatResponseNeutral"]
  n5["ChatResponseFavorable"]
  n6["ChatResponseWelcoming"]
  n7["ChatResponseFriendly"]
  n8["ChatResponseCooperative"]
  n9["AcceptTutorialMission"]
  n10["AcceptTutorialMissionCont"]
  n11["DeclineTutorialMission"]
  n12["DeclineTutorialMissionTargetMarketDock"]
  n13["DeclineTutorialMissionTargetMarketDockOptions"]
  n14["DeclineTutorialMissionComplete"]
  n15["DeclineTutorialMissionCheckHasLoanedFreighter"]
  n16["DeclineTutorialMissionCheckCanAfford"]
  n17["DeclineTutorialMissionDisableOption"]
  n18["DeclineTutorialMissionCompleteEnd"]
  n19["DeclineTutorialMissionLater"]
  s0(["▶ Trigger: PickGreeting"])
  s0 --> n0
  s0 --> n1
  s0 --> n3
  x0>"↗ VNSectorChatInd<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  x0 -->|"‹Chat›"| n4
  x0 -->|"‹Chat›"| n5
  x0 -->|"‹Chat›"| n6
  x0 -->|"‹Chat›"| n7
  x0 -->|"‹Chat›"| n8
  s1(["▶ Trigger: PopulateOptions"])
  s1 --> n12
  f0{{"⚙ AlexandraTutorialIntro"}}
  f0 -.-> n2
  n1 -.-> f0
  n2 -->|"#quot;Sure, you can leave that to me, I'll do my best.#quot;"| n9
  n2 -->|"#quot;I don't think I can.#quot;"| n11
  n9 -->|"Ask for more details"| n10
  n12 -->|"Visit the port for the delivery mission"| n13
  n13 -->|"Deliver it now"| n14
  n13 -->|"Deliver it later"| n19
  f1{{"⚙ TutorialDeliveryMissionHasMaterialsCheck"}}
  f1 -.-> n16
  n13 -.-> f1
  f2{{"⚙ TutorialDeliveryMissionDisableOptionIfNeeded"}}
  f2 -.-> n17
  n13 -.-> f2
  f3{{"⚙ TutorialDeliveryMissionHasTsubame"}}
  f3 -.-> n15
  n13 -.-> f3
  n14 -->|"Continue"| n18
  n19 -->|"Return later"| n18
  h0{{"↺ FireAll PopulateOptions"}}
  n3 -.-> h0
  h1{{"↺ FireBest MarketPostDock"}}
  n18 -.-> h1
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n0,n18 endNode
  class s0,s1 startNode
```


## Events

- **Alexandra Conversation**
  - [UAFDefaultAlexandraGate](UAFDefaultAlexandraGate.md) · `PickGreeting` — ""Access denied, direct communication to the administrator of this regional station is rest…"
  - [UAFDefaultAlexandraFirstGreeting](UAFDefaultAlexandraFirstGreeting.md) · `PickGreeting` — ""So, you've finally come to Nur Station, huh?" a raspy voice calls out to you. "The admini…"
  - [UAFAlexandraMiningAsk](UAFAlexandraMiningAsk.md) · `AlexandraTutorialIntro`
  - [UAFDefaultAlexandraGreeting](UAFDefaultAlexandraGreeting.md) · `PickGreeting` — "The assistant that you meet in the station directs you to a holo-board, similar to the dev…"
  - [UAFAlexandraChatResponseNeutral](UAFAlexandraChatResponseNeutral.md) · `DialogOptionSelected` — "You make your way to the administration building, remembering to call it the palace when c…"
  - [UAFAlexandraChatResponseFavorable](UAFAlexandraChatResponseFavorable.md) · `DialogOptionSelected` — "During one of your visits to the administrator’s office, you try to greet Yamato. "You try…"
  - [UAFAlexandraChatResponseWelcoming](UAFAlexandraChatResponseWelcoming.md) · `DialogOptionSelected` — ""Why do I boost and hijack ships? Can’t a woman have some fun now and again? In fact, you …"
  - [UAFAlexandraChatResponseFriendly](UAFAlexandraChatResponseFriendly.md) · `DialogOptionSelected` — "You were walking around the station, procuring supplies when you feel someone brush up aga…"
  - [UAFAlexandraChatResponseCooperative](UAFAlexandraChatResponseCooperative.md) · `DialogOptionSelected` — "As your fleet made its approach to dock, Alexandra suddenly contacted you. She was dressed…"
- **Tutorial mission**
  - [UAFAlexandraAcceptTutorialMission](UAFAlexandraAcceptTutorialMission.md) · `DialogOptionSelected` — ""Excellent. That's what I wanted to hear from you."…"
  - [UAFAlexandraAcceptTutorialMissionCont](UAFAlexandraAcceptTutorialMissionCont.md) · `DialogOptionSelected` — ""I need you to deliver 500 ores and 500 transplutonic ores to $uaf_delivery_target located…"
  - [UAFAlexandraDeclineTutorialMission](UAFAlexandraDeclineTutorialMission.md) · `DialogOptionSelected` — ""Well, that's too bad, isn't it? I guess I expected a lot. I'll ask someone else." Disappo…"
  - [UAFAlexandraDeclineTutorialMissionTargetMarketDock](UAFAlexandraDeclineTutorialMissionTargetMarketDock.md) · `PopulateOptions`
  - [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md) · `DialogOptionSelected` — "At the port authority office, your transponder ID matches a flagged logistics contract fil…"
  - [UAFAlexandraDeclineTutorialMissionComplete](UAFAlexandraDeclineTutorialMissionComplete.md) · `DialogOptionSelected` — "Port security officers supervise as the cargo is offloaded, scanners passing methodically …"
  - [UAFAlexandraDeclineTutorialMissionCheckHasLoanedFreighter](UAFAlexandraDeclineTutorialMissionCheckHasLoanedFreighter.md) · `UAFAlexandraTutorialDeliveryMissionHasTsubame`
  - [UAFAlexandraDeclineTutorialMissionCheckCanAfford](UAFAlexandraDeclineTutorialMissionCheckCanAfford.md) · `UAFAlexandraTutorialDeliveryMissionHasMaterialsCheck`
  - [UAFAlexandraDeclineTutorialMissionDisableOption](UAFAlexandraDeclineTutorialMissionDisableOption.md) · `UAFAlexandraTutorialDeliveryMissionDisableOptionIfNeeded`
  - [UAFAlexandraDeclineTutorialMissionCompleteEnd](UAFAlexandraDeclineTutorialMissionCompleteEnd.md) · `DialogOptionSelected`
  - [UAFAlexandraDeclineTutorialMissionLater](UAFAlexandraDeclineTutorialMissionLater.md) · `DialogOptionSelected` — "The port official glances over your cargo manifest and gives a small, apologetic shake of …"
- _END Alexandra Conv_

### Commented-out rules (disabled, not in the game)

- `#UAFAlexandraMiningAsk` · trigger `AlexandraMineAsk`
- `#UAFAlexandraMiningAnswerHesitant` · trigger `DialogOptionSelected`
- `#UAFAlexandraMiningAnswerOk` · trigger `DialogOptionSelected`
- `#UAFAlexandraMiningAnswerNo` · trigger `DialogOptionSelected`
- `#UAFDefaultAlexandraGreetingMine` · trigger `PickGreeting`
- `#UAFDefaultAlexandraGreetingMineFriendly` · trigger `PickGreeting`
- `#UAFAlexandraMiningOptionsWant` · trigger `PopulateOptions`
- `#UAFAlexandraMiningOptionsResign` · trigger `PopulateOptions`
- `#UAFAlexandraMiningJoin` · trigger `DialogOptionSelected`
- `#UAFAlexandraMiningResign` · trigger `DialogOptionSelected`
- `#UAFAlexandraMiningReport` · trigger `PopulateOptions`
- `#UAFAlexandraMiningReported` · trigger `DialogOptionSelected`
- `#UAFAlexandraDeclineTutorialMissionTargetMarketDock` · trigger `PopulateOptions`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$canProvideMaterialsForAlexandraTutorialDelivery` | [UAFAlexandraDeclineTutorialMissionCheckCanAfford](UAFAlexandraDeclineTutorialMissionCheckCanAfford.md) | [UAFAlexandraDeclineTutorialMissionDisableOption](UAFAlexandraDeclineTutorialMissionDisableOption.md) |
| `$global.UAFAlexandraDeliverToMarket` | [UAFAlexandraAcceptTutorialMissionCont](UAFAlexandraAcceptTutorialMissionCont.md) | [UAFAlexandraDeclineTutorialMissionTargetMarketDock](UAFAlexandraDeclineTutorialMissionTargetMarketDock.md) |
| `$global.UAFAlexandraDeliveryComplete` | [UAFAlexandraDeclineTutorialMissionComplete](UAFAlexandraDeclineTutorialMissionComplete.md) | [UAFAlexandraDeclineTutorialMissionTargetMarketDock](UAFAlexandraDeclineTutorialMissionTargetMarketDock.md) |
| `$market.id` | – | [UAFAlexandraDeclineTutorialMissionTargetMarketDock](UAFAlexandraDeclineTutorialMissionTargetMarketDock.md) |
| `$oresReqAlexandraTutorialDelivery` | [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md) | [UAFAlexandraDeclineTutorialMissionCheckCanAfford](UAFAlexandraDeclineTutorialMissionCheckCanAfford.md) |
| `$player.UAFMiningAssignment` | – | [UAFDefaultAlexandraGreeting](UAFDefaultAlexandraGreeting.md) |
| `$player.UAFNiaRecommendation` | – | [UAFDefaultAlexandraFirstGreeting](UAFDefaultAlexandraFirstGreeting.md), [UAFDefaultAlexandraGate](UAFDefaultAlexandraGate.md), [UAFDefaultAlexandraGreeting](UAFDefaultAlexandraGreeting.md) |
| `$player.metUAFAlexandra` | [UAFDefaultAlexandraFirstGreeting](UAFDefaultAlexandraFirstGreeting.md) | [UAFDefaultAlexandraFirstGreeting](UAFDefaultAlexandraFirstGreeting.md), [UAFDefaultAlexandraGreeting](UAFDefaultAlexandraGreeting.md) |
| `$player.ore` | – | [UAFAlexandraDeclineTutorialMissionCheckCanAfford](UAFAlexandraDeclineTutorialMissionCheckCanAfford.md) |
| `$player.rare_ore` | – | [UAFAlexandraDeclineTutorialMissionCheckCanAfford](UAFAlexandraDeclineTutorialMissionCheckCanAfford.md) |
| `$rareoresReqAlexandraTutorialDelivery` | [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md) | [UAFAlexandraDeclineTutorialMissionCheckCanAfford](UAFAlexandraDeclineTutorialMissionCheckCanAfford.md) |
