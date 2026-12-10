# UAFCatMinigameBPDisableifNeeded3SP

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 528 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFCatMinigameBPDisableifNeeded3SP`

## How it starts / trigger

- **Trigger:** `UAFCatMinigameBPOptionCDisable`
- Fired by the game or the mod's Java code whenever `UAFCatMinigameBPOptionCDisable` runs and the conditions below are true.

## Conditions and variables checked

```
!UAFPlayerFleet checkStoryPoint 3
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemC "Not enough story points. (Consumes 3 Story Points)"
SetEnabled UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemC false
```
