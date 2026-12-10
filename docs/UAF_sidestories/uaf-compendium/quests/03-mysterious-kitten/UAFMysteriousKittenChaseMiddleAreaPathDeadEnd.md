# UAFMysteriousKittenChaseMiddleAreaPathDeadEnd

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 542 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseMiddleAreaPathDeadEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginMidDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseMiddleAreaPath](UAFMysteriousKittenChaseMiddleAreaPath.md) (option: "Move upward")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginMidDeadEnd
```

Variables / flags checked: `$option`

## Text shown

> It's a dead end.

## Images shown

- Illustration `uaf_cat_encounter_route_b_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b_deadend.png`

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseBeginMid`)
  - Leads to: [UAFMysteriousKittenChaseMiddleAreaPath](UAFMysteriousKittenChaseMiddleAreaPath.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b_deadend
```
