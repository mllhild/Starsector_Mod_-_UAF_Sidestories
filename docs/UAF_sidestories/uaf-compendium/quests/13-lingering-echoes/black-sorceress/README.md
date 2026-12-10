# Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress: Black Sorceress cameo

_[Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFLingeringEchoesPostMissionBlack` (so `UAFLingeringEchoesPostMissionBlackXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["SorceressFleetEncounter"]
  n1["SorceressFleetEncounterAlt"]
  n2["SorceressFleetIntercept"]
  n3["SorceressLeave"]
  s0(["▶ Trigger: BeginFleetEncounter"])
  s0 --> n0
  s0 --> n1
  s1(["▶ Trigger: OpenCommLink"])
  s1 --> n2
  s2(["▶ Option added by Java code: defaultLeave"])
  s2 --> n3
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2 startNode
```


## Events

- **(no section header)**
  - [UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter](UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter.md) · `BeginFleetEncounter` — "Your comms officer grabs your attention, letting you know someone or something attempts to…"
  - [UAFLingeringEchoesPostMissionBlackSorceressFleetEncounterAlt](UAFLingeringEchoesPostMissionBlackSorceressFleetEncounterAlt.md) · `BeginFleetEncounter`
  - [UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept](UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept.md) · `OpenCommLink` — ""Subject identification confirmed. Codename: Starfarer. Greetings, the Automata Expedition…"
  - [UAFLingeringEchoesPostMissionBlackSorceressLeave](UAFLingeringEchoesPostMissionBlackSorceressLeave.md) · `DialogOptionSelected`

### Commented-out rules (disabled, not in the game)

- `#Black Sorceress Cameo` · trigger `#Use the distance thing instead of fleet comm`
- `#UAFLingeringEchoesPostMissionBlackSorceressFleetInterceptOLD` · trigger `UAFLingeringEchoes_BlackSorceressEncounter`
- `#UAFLingeringEchoesPostMissionBlackSorceressFleetInterceptAcceptFire` · trigger `UAFLingeringEchoesBlackSorceressEncounterOptions`
- `#UAFLingeringEchoesPostMissionBlackSorceressFleetInterceptRejectFire` · trigger `UAFLingeringEchoesBlackSorceressEncounterOptions`
- `#UAFLingeringEchoesPostMissionBlackSorceressFleetInterceptAccept` · trigger `DialogOptionSelected`
- `#UAFLingeringEchoesPostMissionBlackSorceressFleetInterceptReject` · trigger `DialogOptionSelected`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$UAF_LingeringEchoesBlackSorceressFleet` | – | [UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter](UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter.md), [UAFLingeringEchoesPostMissionBlackSorceressFleetEncounterAlt](UAFLingeringEchoesPostMissionBlackSorceressFleetEncounterAlt.md), [UAFLingeringEchoesPostMissionBlackSorceressLeave](UAFLingeringEchoesPostMissionBlackSorceressLeave.md) |
| `$entity.UAF_LingeringEchoesBlackSorceressFleet` | – | [UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept](UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept.md) |
| `$global.UAFLingeringEchoesPostMissionBlackSorceressIntercepted` | [UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter](UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter.md) | – |
| `$global.UAFLingeringEchoesPostMissionBlackSorceressIntroduction` | [UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept](UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept.md), [UAFLingeringEchoesPostMissionBlackSorceressLeave](UAFLingeringEchoesPostMissionBlackSorceressLeave.md) | [UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter](UAFLingeringEchoesPostMissionBlackSorceressFleetEncounter.md), [UAFLingeringEchoesPostMissionBlackSorceressFleetEncounterAlt](UAFLingeringEchoesPostMissionBlackSorceressFleetEncounterAlt.md), [UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept](UAFLingeringEchoesPostMissionBlackSorceressFleetIntercept.md) |
