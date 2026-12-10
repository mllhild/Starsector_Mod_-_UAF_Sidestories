# UAFMysteriousKittenChaseLeftArea4

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 515 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopArea`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea3](UAFMysteriousKittenChaseLeftArea3.md) (option: "Proceed forward")
  - [UAFMysteriousKittenChaseLeftArea5RightPathway](UAFMysteriousKittenChaseLeftArea5RightPathway.md) (option: "Leftward Path")
  - [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md) (option: "Right Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopArea
```

Variables / flags checked: `$option`

## Text shown

> There are two pathways here, left and right.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_top` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_top.png`
- Sound/music: `UAFModularSFXPlayer ui_uaf_footsteps`

## Player options

- **"Left Path"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md)
  - Availability: always shown
- **"Right Path"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5RightPathway](UAFMysteriousKittenChaseLeftArea5RightPathway.md)
  - Availability: always shown
- **"Move downward"** (`UAFMysteriousKittenChaseAreaCForkLeftPathwayUp`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea3](UAFMysteriousKittenChaseLeftArea3.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_top
UAFModularSFXPlayer ui_uaf_footsteps
```
