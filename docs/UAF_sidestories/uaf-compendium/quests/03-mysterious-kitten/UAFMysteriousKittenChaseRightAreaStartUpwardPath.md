# UAFMysteriousKittenChaseRightAreaStartUpwardPath

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 552 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaStartUpwardPath`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaAUpwardPath`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaStart](UAFMysteriousKittenChaseRightAreaStart.md) (option: "Upward Path")
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEnd](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEnd.md) (option: "Go back")
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3.md) (option: "Keep running")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaAUpwardPath
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path.

## Images shown

- Illustration `uaf_cat_encounter_route_b` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b.png`

## Player options

- **"Upward Path"** (`UAFMysteriousKittenChaseBeginAreaAUpwardPathDeadEnd`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEnd](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEnd.md), [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt.md)
  - Availability: always shown
- **"Downward Path"** (`UAFMysteriousKittenChaseBeginRightAreaA`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStart](UAFMysteriousKittenChaseRightAreaStart.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b
```
