# UAFMysteriousKittenChaseRightAreaStart

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 551 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginRightAreaA`.
- **Reached from:**
  - [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md) (option: "Right Path")
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPath](UAFMysteriousKittenChaseRightAreaStartUpwardPath.md) (option: "Downward Path")
  - [UAFMysteriousKittenChaseRightAreaARightFork](UAFMysteriousKittenChaseRightAreaARightFork.md) (option: "Left Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginRightAreaA
```

Variables / flags checked: `$option`

## Text shown

> The kitten is nowhere to be found.

## Images shown

- Illustration `uaf_cat_encounter_route_a_start_fork` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_start_fork.png`
- Sound/music: `UAFModularSFXPlayer ui_uaf_footsteps`

## Player options

- **"Upward Path"** (`UAFMysteriousKittenChaseBeginAreaAUpwardPath`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStartUpwardPath](UAFMysteriousKittenChaseRightAreaStartUpwardPath.md)
  - Availability: always shown
- **"Right Path"** (`UAFMysteriousKittenChaseBeginAreaARightFork`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightFork](UAFMysteriousKittenChaseRightAreaARightFork.md)
  - Availability: always shown
- **"Downward path (Return to start)"** (`UAFMysteriousKittenChaseContinue`)
  - Leads to: [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_start_fork
UAFModularSFXPlayer ui_uaf_footsteps
```
