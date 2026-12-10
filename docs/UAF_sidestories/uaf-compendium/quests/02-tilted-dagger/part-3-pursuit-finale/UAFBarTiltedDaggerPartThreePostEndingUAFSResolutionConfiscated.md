# UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 466 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_nur_station_market score:1000
$global.UAFTiltedDaggerMissionPartThree_Completed
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderInvoluntary
!$global.UAFTiltedDaggerPostEndingAlexandraReprimandPlayer
```

Variables / flags checked: `$global.UAFTiltedDaggerMissionPartThree_Completed`, `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderInvoluntary`, `$global.UAFTiltedDaggerPostEndingAlexandraReprimandPlayer`, `$market.id`

## Text shown

> As you disembark from your ship, a small group seems to be in your way. Alexandra is mid-conversation with a woman with purple hair when she spots you. She makes a motion for you to come hither. The purple-haired woman promptly leaves before you can make out her face. As you approach, Alexandra's face curls into a smile.

## Images shown

- Portrait of `uaf_alexandra`

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartThreePostEndingResolutionConfiscated` → [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedInitialize](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedInitialize.md)

## Full script

```
ShowPersonVisual true uaf_alexandra
FireAll UAFTiltedDaggerPartThreePostEndingResolutionConfiscated
```
