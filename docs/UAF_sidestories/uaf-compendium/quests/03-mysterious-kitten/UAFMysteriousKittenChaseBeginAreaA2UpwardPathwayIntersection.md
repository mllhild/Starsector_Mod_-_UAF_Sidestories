# UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 573 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection`.
- **Reached from:**
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPath](UAFMysteriousKittenChaseBeginAreaA2UpwardPath.md) (option: "Upward Path")
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight.md) (option: "Left Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_fork_top_intersection` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_fork_top_intersection.png`

## Player options

- **"Right Path"** (`UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight`)
  - Leads to: [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight.md)
  - Availability: always shown
- **"Downward Path"** (`UAFMysteriousKittenChaseBeginAreaA2UpwardPath`)
  - Leads to: [UAFMysteriousKittenChaseBeginAreaA2UpwardPath](UAFMysteriousKittenChaseBeginAreaA2UpwardPath.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_fork_top_intersection
```
