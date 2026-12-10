# Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress: Davos 'The Crow' Tamor

_[Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFLingeringEchoesPostMissionDavos` (so `UAFLingeringEchoesPostMissionDavosXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor"]
  n1["UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor"]
  n2["UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData"]
  n3["UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora"]
  n4["MarketDockGate"]
  n5["MarketDockGateLeave"]
  n6["MarketDockZiggurat"]
  n7["MarketDockZigguratCont"]
  n8["MarketDockZigguratCont1"]
  n9["MarketDockZigguratLeave"]
  n10["MarketDockRadiant"]
  n11["MarketDockRadiantCont"]
  n12["MarketDockRadiantCont1"]
  n13["MarketDockRadiantOptionA"]
  n14["MarketDockRadiantOptionB"]
  n15["MarketDockRadiantOptionC"]
  n16["MarketDockRadiantLeave"]
  n17["UAFdefaultCrowGreeting"]
  s0(["▶ Trigger: OpenCommLink"])
  s0 --> n0
  s0 --> n1
  s0 --> n2
  s0 --> n3
  s1(["▶ Trigger: MarketPostDock"])
  s1 --> n4
  s1 --> n6
  s1 --> n10
  s2(["▶ Trigger: PickGreeting"])
  s2 --> n17
  n4 -->|"Be on your way to the docks"| n5
  n6 -->|"What are they looking at...?"| n7
  n7 -->|"#quot;...#quot;"| n8
  n8 -->|"Be on your way to the docks"| n9
  n10 -->|"#quot;What's all this about?#quot;"| n11
  n11 -->|"Follow Crow"| n12
  n12 -->|"#quot;What made everyone so angry?#quot;"| n13
  n12 -->|"#quot;Why did you look at me like that?#quot;"| n14
  n12 -->|"Stay silent"| n15
  n13 -->|"Leave the lounge"| n16
  n14 -->|"Leave the lounge"| n16
  n15 -->|"Leave the lounge"| n16
  h0{{"↺ FireBest MarketPostDock"}}
  n5 -.-> h0
  n9 -.-> h0
  n16 -.-> h0
  h1{{"↺ FireAll PopulateOptions"}}
  n17 -.-> h1
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n5,n9,n16 endNode
  class s0,s1,s2 startNode
```


## Events

- **Lyora's unique reactive fleet dialog**
  - [UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor.md) · `OpenCommLink` — ""Greetings, captain. Stay focused and locked-in. Don't stray too far away from my fleet. W…"
  - [UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor.md) · `OpenCommLink` — ""Greetings, captain. We're going through the wreckage trying to find out exactly what happ…"
  - [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData.md) · `OpenCommLink` — ""Captain, I'm readying weapons. I don't know who or what those are but if they're looking …"
  - [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora.md) · `OpenCommLink` — "Lyora's exhausted face appears on your comm-screen. "Ah, captain…" Her mouth opens and clo…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockGate](UAFLingeringEchoesPostMissionDavosMarketDockGate.md) · `MarketPostDock` — "After landing, you run into Crow and Mantis. The man greets you with a soft acknowledgemen…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockGateLeave](UAFLingeringEchoesPostMissionDavosMarketDockGateLeave.md) · `DialogOptionSelected`
- **Ziggurat**
  - [UAFLingeringEchoesPostMissionDavosMarketDockZiggurat](UAFLingeringEchoesPostMissionDavosMarketDockZiggurat.md) · `MarketPostDock` — "As you walk through the hangar, you notice the hangar crews behaving strangely. They speak…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont](UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont.md) · `DialogOptionSelected` — "Those that notice you give you a wide berth. As you walk through the crowd, curious to wha…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont1](UAFLingeringEchoesPostMissionDavosMarketDockZigguratCont1.md) · `DialogOptionSelected` — "Security personnel arrive to ease the commotion, encouraging everyone to resume their resp…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockZigguratLeave](UAFLingeringEchoesPostMissionDavosMarketDockZigguratLeave.md) · `DialogOptionSelected`
- **Radiant**
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiant](UAFLingeringEchoesPostMissionDavosMarketDockRadiant.md) · `MarketPostDock` — "As you exit your ship, you are greeted by a platoon of marines instead of the usual securi…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont.md) · `DialogOptionSelected` — "The marines refuse to answer you and continue to escort you to the lobby where Crow and Ma…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1.md) · `DialogOptionSelected` — "He gestures to the marines, and they seem content to leave you in Crow's company. The pair…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionA](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionA.md) · `DialogOptionSelected` — "Unwilling to be dismissed without any answers, you give your question to Crow. Crow gives …"
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionB](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionB.md) · `DialogOptionSelected` — "Unwilling to be dismissed without any answers, you give your question to Crow. The man pau…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionC](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionC.md) · `DialogOptionSelected` — "Unwilling to disturb them further, you let the strange duo go. It isn't long before they d…"
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantLeave](UAFLingeringEchoesPostMissionDavosMarketDockRadiantLeave.md) · `DialogOptionSelected`
- **Crow's greetings**
  - [UAFdefaultCrowGreeting](UAFdefaultCrowGreeting.md) · `PickGreeting` — ""Greetings, we've been expecting you." OR "Mm. It's you. Here on business I presume?" OR "…"

### Commented-out rules (disabled, not in the game)

- `#Davos 'The Crow' Tamor at Lunamun` · trigger `#This is fucking dumb I hate this, gah!`

## Flags and variables

| Variable / flag                                                   | Set in                                                                                                                  | Checked in                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `$entity.UAF_LingeringEchoesLyoraFleet`                           | –                                                                                                                       | [UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor.md), [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData.md), [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora.md), [UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor.md) |
| `$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated` | –                                                                                                                       | [UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor.md), [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData.md), [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora.md), [UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor.md) |
| `$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated`  | –                                                                                                                       | [UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor.md), [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData.md), [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora.md), [UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor.md) |
| `$global.UAFLingeringEchoesLyoraHasOrbitedItFirst`                | –                                                                                                                       | [UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor.md), [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData.md), [UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora](UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora.md), [UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor](UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor.md) |
| `$global.UAFLingeringEchoesMissionCompleted`                      | –                                                                                                                       | [UAFLingeringEchoesPostMissionDavosMarketDockGate](UAFLingeringEchoesPostMissionDavosMarketDockGate.md), [UAFLingeringEchoesPostMissionDavosMarketDockRadiant](UAFLingeringEchoesPostMissionDavosMarketDockRadiant.md), [UAFLingeringEchoesPostMissionDavosMarketDockZiggurat](UAFLingeringEchoesPostMissionDavosMarketDockZiggurat.md)                                                                                                                                                                                                                                                |
| `$global.gatesActive`                                             | –                                                                                                                       | [UAFLingeringEchoesPostMissionDavosMarketDockGate](UAFLingeringEchoesPostMissionDavosMarketDockGate.md)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `$global.playerCanUseGates`                                       | –                                                                                                                       | [UAFLingeringEchoesPostMissionDavosMarketDockGate](UAFLingeringEchoesPostMissionDavosMarketDockGate.md)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `$market.id`                                                      | –                                                                                                                       | [UAFLingeringEchoesPostMissionDavosMarketDockGate](UAFLingeringEchoesPostMissionDavosMarketDockGate.md), [UAFLingeringEchoesPostMissionDavosMarketDockRadiant](UAFLingeringEchoesPostMissionDavosMarketDockRadiant.md), [UAFLingeringEchoesPostMissionDavosMarketDockZiggurat](UAFLingeringEchoesPostMissionDavosMarketDockZiggurat.md)                                                                                                                                                                                                                                                |
| `$market.uaf_lunamun_dock_cd`                                     | –                                                                                                                       | [UAFLingeringEchoesPostMissionDavosMarketDockRadiant](UAFLingeringEchoesPostMissionDavosMarketDockRadiant.md), [UAFLingeringEchoesPostMissionDavosMarketDockZiggurat](UAFLingeringEchoesPostMissionDavosMarketDockZiggurat.md)                                                                                                                                                                                                                                                                                                                                                         |
| `$player.UAFLingeringEchoesDavosAskedAboutRadiant`                | [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1.md) | [UAFLingeringEchoesPostMissionDavosMarketDockRadiant](UAFLingeringEchoesPostMissionDavosMarketDockRadiant.md)                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `$player.UAFLingeringEchoesDavosAskedAboutYourGateTravel`         | [UAFLingeringEchoesPostMissionDavosMarketDockGate](UAFLingeringEchoesPostMissionDavosMarketDockGate.md)                 | [UAFLingeringEchoesPostMissionDavosMarketDockGate](UAFLingeringEchoesPostMissionDavosMarketDockGate.md), [UAFLingeringEchoesPostMissionDavosMarketDockRadiant](UAFLingeringEchoesPostMissionDavosMarketDockRadiant.md), [UAFLingeringEchoesPostMissionDavosMarketDockZiggurat](UAFLingeringEchoesPostMissionDavosMarketDockZiggurat.md)                                                                                                                                                                                                                                                |
| `$player.UAFLingeringEchoesDavosAskedAboutZiggurat`               | [UAFLingeringEchoesPostMissionDavosMarketDockZiggurat](UAFLingeringEchoesPostMissionDavosMarketDockZiggurat.md)         | [UAFLingeringEchoesPostMissionDavosMarketDockRadiant](UAFLingeringEchoesPostMissionDavosMarketDockRadiant.md), [UAFLingeringEchoesPostMissionDavosMarketDockZiggurat](UAFLingeringEchoesPostMissionDavosMarketDockZiggurat.md)                                                                                                                                                                                                                                                                                                                                                         |
