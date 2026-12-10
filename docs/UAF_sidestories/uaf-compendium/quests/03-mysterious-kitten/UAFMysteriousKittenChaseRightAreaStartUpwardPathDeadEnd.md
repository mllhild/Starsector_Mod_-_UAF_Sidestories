# UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEnd

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 553 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaAUpwardPathDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPath](UAFMysteriousKittenChaseRightAreaStartUpwardPath.md) (option: "Upward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaAUpwardPathDeadEnd
```

Variables / flags checked: `$option`

## Text shown

> It's a dead end.

## Images shown

- Illustration `uaf_cat_encounter_route_b_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b_deadend.png`

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseBeginAreaAUpwardPath`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStartUpwardPath](UAFMysteriousKittenChaseRightAreaStartUpwardPath.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b_deadend
```
