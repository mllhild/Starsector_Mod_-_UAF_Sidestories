# UAFMysteriousKittenChaseLeftArea

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 504 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginLeft`.
- **Reached from:**
  - [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md) (option: "Left Path")
  - [UAFMysteriousKittenChaseLeftAreaDeadEndPath](UAFMysteriousKittenChaseLeftAreaDeadEndPath.md) (option: "Move rightward")
  - [UAFMysteriousKittenChaseLeftAreaAnotherFork](UAFMysteriousKittenChaseLeftAreaAnotherFork.md) (option: "Downward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginLeft
```

Variables / flags checked: `$option`

## Text shown

> The kitten is nowhere to be found.

## Images shown

- Illustration `uaf_cat_encounter_route_c_begin` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_begin.png`
- Sound/music: `UAFModularSFXPlayer ui_uaf_footsteps`

## Player options

- **"Left Path"** (`UAFMysteriousKittenChaseAreaCBeginLeft`)
  - Leads to: [UAFMysteriousKittenChaseLeftAreaDeadEndPath](UAFMysteriousKittenChaseLeftAreaDeadEndPath.md)
  - Availability: always shown
- **"Upward Path"** (`UAFMysteriousKittenChaseBeginUpwardFork`)
  - Leads to: [UAFMysteriousKittenChaseLeftAreaAnotherFork](UAFMysteriousKittenChaseLeftAreaAnotherFork.md)
  - Availability: always shown
- **"Downward path (Return to start)"** (`UAFMysteriousKittenChaseContinue`)
  - Leads to: [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_begin
UAFModularSFXPlayer ui_uaf_footsteps
```
