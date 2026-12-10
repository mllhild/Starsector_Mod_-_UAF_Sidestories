# UAFMysteriousKittenChaseLeftArea1

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 512 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCForkRight`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftAreaAnotherFork](UAFMysteriousKittenChaseLeftAreaAnotherFork.md) (option: "Upward Path")
  - [UAFMysteriousKittenChaseLeftArea2](UAFMysteriousKittenChaseLeftArea2.md) (option: "Return to previous path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCForkRight
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path.

## Images shown

- Illustration `uaf_cat_encounter_route_b` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b.png`

## Player options

- **"Keep walking forward"** (`UAFMysteriousKittenChaseAreaCForkRightDeadEnd`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea2](UAFMysteriousKittenChaseLeftArea2.md)
  - Availability: always shown
- **"Move downward"** (`UAFMysteriousKittenChaseBeginUpwardFork`)
  - Leads to: [UAFMysteriousKittenChaseLeftAreaAnotherFork](UAFMysteriousKittenChaseLeftAreaAnotherFork.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b
```
