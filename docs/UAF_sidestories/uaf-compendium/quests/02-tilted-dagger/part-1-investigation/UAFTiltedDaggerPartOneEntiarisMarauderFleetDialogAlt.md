# UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 61 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$UAF_TiltedDaggerPartOnePirateFleet  score:10000
$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA score:10000
$entity.ignorePlayerCommRequests score:10000
```

Variables / flags checked: `$UAF_TiltedDaggerPartOnePirateFleet`, `$entity.ignorePlayerCommRequests`, `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
EndConversation NO_CONTINUE
#$shownFleetDescAlready = true 1000
```
