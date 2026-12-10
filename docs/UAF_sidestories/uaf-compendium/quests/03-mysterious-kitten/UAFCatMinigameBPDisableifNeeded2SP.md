# UAFCatMinigameBPDisableifNeeded2SP

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 527 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFCatMinigameBPDisableifNeeded2SP`

## How it starts / trigger

- **Trigger:** `UAFCatMinigameBPOptionBDisable`
- Fired by the game or the mod's Java code whenever `UAFCatMinigameBPOptionBDisable` runs and the conditions below are true.

## Conditions and variables checked

```
!UAFPlayerFleet checkStoryPoint 2
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemB "Not enough story points. (Consumes 2 Story Points)"
SetEnabled UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemB false
```
