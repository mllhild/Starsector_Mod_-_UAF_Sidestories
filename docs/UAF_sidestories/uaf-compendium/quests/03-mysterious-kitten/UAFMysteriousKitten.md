# UAFMysteriousKitten

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 488 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKitten`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_station_vermilion_market
$global.UAFNiaLynxQuestTrigger
!$player.UAFSeenMysteriousFigure
UAFVN Random 30 100
!$player.uaf_seen_again
!$global.uaf_kitten_problem
```

Variables / flags checked: `$global.UAFNiaLynxQuestTrigger`, `$global.uaf_kitten_problem`, `$market.id`, `$player.UAFSeenMysteriousFigure`, `$player.uaf_seen_again`

Condition commands: `UAFVN`

## Text shown

> Mysterious silhouette appears among the pipelines, it seems small yet feels dangerous, as if it's stalking something.

## Images shown

_No image change._

## Player options

- **"Approach the shadowy silhouette "** (`UAFMysteriousKittenSeen`)
  - Leads to: [UAFMysteriousKittenSeen](UAFMysteriousKittenSeen.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFMysteriousKittenSeen "Approach the shadowy silhouette " ...
```
