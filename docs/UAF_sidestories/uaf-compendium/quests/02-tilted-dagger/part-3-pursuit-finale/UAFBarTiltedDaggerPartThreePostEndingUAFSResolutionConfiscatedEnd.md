# UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 469 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThreePostEndingResolutionConfiscatedSceneEnd`.
- **Reached from:**
  - [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption.md) (option: "Be on your way")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThreePostEndingResolutionConfiscatedSceneEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

Also runs: `FireBest MarketPostDock` (generic/shared menu trigger)

## Full script

```
ShowDefaultVisual
EndConversation DO_NOT_FIRE
FireBest MarketPostDock
```
