# UAFMysteriousKittenChaseMiddleAreaPath

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 541 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseMiddleAreaPath`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginMid`.
- **Reached from:**
  - [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md) (option: "Middle Path")
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEnd](UAFMysteriousKittenChaseMiddleAreaPathDeadEnd.md) (option: "Go back")
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3.md) (option: "Keep running")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginMid
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path.

## Images shown

- Illustration `uaf_cat_encounter_route_b` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b.png`

## Player options

- **"Move upward"** (`UAFMysteriousKittenChaseBeginMidDeadEnd`)
  - Leads to: [UAFMysteriousKittenChaseMiddleAreaPathDeadEnd](UAFMysteriousKittenChaseMiddleAreaPathDeadEnd.md), [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt.md)
  - Availability: always shown
- **"Move downward (Return to start)"** (`UAFMysteriousKittenChaseContinue`)
  - Leads to: [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b
```
