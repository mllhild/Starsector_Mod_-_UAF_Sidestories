# UAFMysteriousKittenChaseBeginAreaA2UpwardPath

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 572 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseBeginAreaA2UpwardPath`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2UpwardPath`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaARightFork](UAFMysteriousKittenChaseRightAreaARightFork.md) (option: "Upward Path")
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection.md) (option: "Downward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2UpwardPath
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_fork_top_intersection_2_proceed` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_fork_top_intersection_2_proceed.png`

## Player options

- **"Upward Path"** (`UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection`)
  - Leads to: [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection.md)
  - Availability: always shown
- **"Downward Path"** (`UAFMysteriousKittenChaseBeginAreaARightFork`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightFork](UAFMysteriousKittenChaseRightAreaARightFork.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_fork_top_intersection_2_proceed
#UAFModularSFXPlayer ui_uaf_footsteps
```
