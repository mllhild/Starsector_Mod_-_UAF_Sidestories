# UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 565 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2DownwardPathwayIntersection`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaARightForkDownward](UAFMysteriousKittenChaseRightAreaARightForkDownward.md) (option: "Downward Path")
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway.md) (option: "Left Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2DownwardPathwayIntersection
```

Variables / flags checked: `$option`

## Text shown

> The path continues.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_down_intersection` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_down_intersection.png`

## Player options

- **"Upward Path"** (`UAFMysteriousKittenChaseBeginAreaA2Downward`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownward](UAFMysteriousKittenChaseRightAreaARightForkDownward.md)
  - Availability: always shown
- **"Right Path"** (`UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathway`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_down_intersection
```
