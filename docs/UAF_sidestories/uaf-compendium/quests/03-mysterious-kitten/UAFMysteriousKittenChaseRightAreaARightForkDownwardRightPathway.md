# UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 566 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathway`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection](UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection.md) (option: "Right Path")
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd.md) (option: "Go back")
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire.md) (option: "Go back")
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired.md) (option: "Go back")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathway
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_down_intersection_proceed` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_down_intersection_proceed.png`
- Sound/music: `UAFModularSFXPlayer ui_uaf_footsteps`

## Player options

- **"Left Path"** (`UAFMysteriousKittenChaseBeginAreaA2DownwardPathwayIntersection`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection](UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection.md)
  - Availability: always shown
- **"Right Path"** (`UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathwayDeadEnd`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd.md), [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_down_intersection_proceed
UAFModularSFXPlayer ui_uaf_footsteps
```
