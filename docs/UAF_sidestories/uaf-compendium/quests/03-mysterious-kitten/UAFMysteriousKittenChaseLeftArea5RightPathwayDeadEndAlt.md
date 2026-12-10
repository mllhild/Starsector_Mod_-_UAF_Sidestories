# UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 519 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPathDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea5RightPathway](UAFMysteriousKittenChaseLeftArea5RightPathway.md) (option: "Rightward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPathDeadEnd
UAFVN Random 30 100
!$player.UAFCatMinigameWingPerseEncounter
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingPerseEncounter`

Condition commands: `UAFVN`

## Text shown

> It's a dead end but something is written on the wall. It says...
>
> [The chances of you getting killed by Persephone are few, but never zero.]
>
> You wonder what it means but you shrug it off as trivial vandalism. As you turn back, someone stands in your way, preventing you from proceeding.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_top_right_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_top_right_deadend.png`

## Player options

- **""!!!""** (`UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_top_right_deadend
SetTextHighlightColors "255,30,30,255" 
SetTextHighlights "[The chances of you getting killed by Persephone are few, but never zero.]"
```
