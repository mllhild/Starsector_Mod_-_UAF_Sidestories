# UAFMysteriousKittenChaseLeftArea3

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 514 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCForkLeftPathwayUp`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftAreaAnotherFork](UAFMysteriousKittenChaseLeftAreaAnotherFork.md) (option: "Left Upward Path")
  - [UAFMysteriousKittenChaseLeftArea4](UAFMysteriousKittenChaseLeftArea4.md) (option: "Move downward")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCForkLeftPathwayUp
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this passageway.

## Images shown

- Illustration `uaf_cat_encounter_route_b` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b.png`

## Player options

- **"Proceed forward"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopArea`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea4](UAFMysteriousKittenChaseLeftArea4.md)
  - Availability: always shown
- **"Proceed downward"** (`UAFMysteriousKittenChaseBeginUpwardFork`)
  - Leads to: [UAFMysteriousKittenChaseLeftAreaAnotherFork](UAFMysteriousKittenChaseLeftAreaAnotherFork.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b
```
