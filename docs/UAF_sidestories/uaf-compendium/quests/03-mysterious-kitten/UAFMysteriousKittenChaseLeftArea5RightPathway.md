# UAFMysteriousKittenChaseLeftArea5RightPathway

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 516 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea5RightPathway`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPath`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea4](UAFMysteriousKittenChaseLeftArea4.md) (option: "Right Path")
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEnd](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEnd.md) (option: "Go back")
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2.md) (option: "Keep running")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPath
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this passageway.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_a_route` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_a_route.png`

## Player options

- **"Leftward Path"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopArea`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea4](UAFMysteriousKittenChaseLeftArea4.md)
  - Availability: always shown
- **"Rightward Path"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPathDeadEnd`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEnd](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEnd.md), [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_a_route
```
