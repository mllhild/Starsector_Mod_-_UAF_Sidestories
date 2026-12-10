# UAFMysteriousKittenChaseRightAreaARightForkDownward

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 564 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaARightForkDownward`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2Downward`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaARightFork](UAFMysteriousKittenChaseRightAreaARightFork.md) (option: "Downward Path")
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection](UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection.md) (option: "Upward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2Downward
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_down` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_down.png`

## Player options

- **"Upward Path"** (`UAFMysteriousKittenChaseBeginAreaARightFork`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightFork](UAFMysteriousKittenChaseRightAreaARightFork.md)
  - Availability: always shown
- **"Downward Path"** (`UAFMysteriousKittenChaseBeginAreaA2DownwardPathwayIntersection`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection](UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_down
```
