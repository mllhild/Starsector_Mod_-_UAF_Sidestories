# UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 574 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight`.
- **Reached from:**
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection.md) (option: "Right Path")
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd.md) (option: "Go back (Return to previous path)")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path. There are left and upward paths.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_fork_top_intersection_2` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_fork_top_intersection_2.png`
- Sound/music: `UAFModularSFXPlayer ui_uaf_footsteps`

## Player options

- **"Upward Path"** (`UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd`)
  - Leads to: [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd.md)
  - Availability: always shown
- **"Left Path"** (`UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection`)
  - Leads to: [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_fork_top_intersection_2
UAFModularSFXPlayer ui_uaf_footsteps
```
