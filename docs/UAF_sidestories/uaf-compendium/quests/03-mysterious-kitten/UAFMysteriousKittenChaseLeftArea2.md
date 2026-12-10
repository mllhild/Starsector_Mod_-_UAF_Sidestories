# UAFMysteriousKittenChaseLeftArea2

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 513 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCForkRightDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea1](UAFMysteriousKittenChaseLeftArea1.md) (option: "Keep walking forward")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCForkRightDeadEnd
```

Variables / flags checked: `$option`

## Text shown

> It's a dead end.

## Images shown

- Illustration `uaf_cat_encounter_route_b_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b_deadend.png`

## Player options

- **"Return to previous path"** (`UAFMysteriousKittenChaseAreaCForkRight`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea1](UAFMysteriousKittenChaseLeftArea1.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b_deadend
```
