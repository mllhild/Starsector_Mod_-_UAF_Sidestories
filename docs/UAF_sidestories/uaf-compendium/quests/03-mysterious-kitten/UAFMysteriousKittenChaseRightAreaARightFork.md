# UAFMysteriousKittenChaseRightAreaARightFork

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 563 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaARightFork`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaARightFork`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaStart](UAFMysteriousKittenChaseRightAreaStart.md) (option: "Right Path")
  - [UAFMysteriousKittenChaseRightAreaARightForkDownward](UAFMysteriousKittenChaseRightAreaARightForkDownward.md) (option: "Upward Path")
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPath](UAFMysteriousKittenChaseBeginAreaA2UpwardPath.md) (option: "Downward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaARightFork
```

Variables / flags checked: `$option`

## Text shown

> The kitten is nowhere to be found.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_fork_right` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_fork_right.png`
- Sound/music: `UAFModularSFXPlayer ui_uaf_footsteps`

## Player options

- **"Upward Path"** (`UAFMysteriousKittenChaseBeginAreaA2UpwardPath`)
  - Leads to: [UAFMysteriousKittenChaseBeginAreaA2UpwardPath](UAFMysteriousKittenChaseBeginAreaA2UpwardPath.md)
  - Availability: always shown
- **"Left Path"** (`UAFMysteriousKittenChaseBeginRightAreaA`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStart](UAFMysteriousKittenChaseRightAreaStart.md)
  - Availability: always shown
- **"Downward Path"** (`UAFMysteriousKittenChaseBeginAreaA2Downward`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownward](UAFMysteriousKittenChaseRightAreaARightForkDownward.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_fork_right
UAFModularSFXPlayer ui_uaf_footsteps
```
