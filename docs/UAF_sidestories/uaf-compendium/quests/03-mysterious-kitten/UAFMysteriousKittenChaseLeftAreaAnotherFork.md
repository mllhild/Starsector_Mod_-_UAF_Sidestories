# UAFMysteriousKittenChaseLeftAreaAnotherFork

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 511 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftAreaAnotherFork`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginUpwardFork`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea](UAFMysteriousKittenChaseLeftArea.md) (option: "Upward Path")
  - [UAFMysteriousKittenChaseLeftArea1](UAFMysteriousKittenChaseLeftArea1.md) (option: "Move downward")
  - [UAFMysteriousKittenChaseLeftArea3](UAFMysteriousKittenChaseLeftArea3.md) (option: "Proceed downward")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginUpwardFork
```

Variables / flags checked: `$option`

## Text shown

> The kitten is nowhere to be found.

## Images shown

- Illustration `uaf_cat_encounter_route_c_fork` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_fork.png`
- Sound/music: `UAFModularSFXPlayer ui_uaf_footsteps`

## Player options

- **"Left Upward Path"** (`UAFMysteriousKittenChaseAreaCForkLeftPathwayUp`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea3](UAFMysteriousKittenChaseLeftArea3.md)
  - Availability: always shown
- **"Upward Path"** (`UAFMysteriousKittenChaseAreaCForkRight`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea1](UAFMysteriousKittenChaseLeftArea1.md)
  - Availability: always shown
- **"Downward Path"** (`UAFMysteriousKittenChaseBeginLeft`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea](UAFMysteriousKittenChaseLeftArea.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_fork
UAFModularSFXPlayer ui_uaf_footsteps
```
