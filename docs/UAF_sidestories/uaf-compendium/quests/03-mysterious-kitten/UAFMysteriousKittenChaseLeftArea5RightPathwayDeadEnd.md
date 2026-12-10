# UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEnd

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 517 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPathDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea5RightPathway](UAFMysteriousKittenChaseLeftArea5RightPathway.md) (option: "Rightward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPathDeadEnd
```

Variables / flags checked: `$option`

## Text shown

> It's a dead end.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_top_right_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_top_right_deadend.png`

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5RightPathway](UAFMysteriousKittenChaseLeftArea5RightPathway.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_top_right_deadend
```
