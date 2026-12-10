# UAFMysteriousKittenChaseLeftArea5

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 525 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea5`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPath`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea4](UAFMysteriousKittenChaseLeftArea4.md) (option: "Left Path")
  - [UAFMysteriousKittenChaseLeftArea6](UAFMysteriousKittenChaseLeftArea6.md) (option: "Go back")
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireA](UAFMysteriousKittenChaseLeftArea6WingBPAcquireA.md) (option: "Go back")
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup.md) (option: "Go back")
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup.md) (option: "Go back")
  - [UAFMysteriousKittenChaseLeftArea6aWingAcquired](UAFMysteriousKittenChaseLeftArea6aWingAcquired.md) (option: "Go back")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPath
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this passageway.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_a_route` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_a_route.png`

## Player options

- **"Left Path"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathItem`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea6](UAFMysteriousKittenChaseLeftArea6.md), [UAFMysteriousKittenChaseLeftArea6aWingAcquired](UAFMysteriousKittenChaseLeftArea6aWingAcquired.md)
  - Availability: always shown
- **"Right Path"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopArea`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea4](UAFMysteriousKittenChaseLeftArea4.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_a_route
```
