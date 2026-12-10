# UAFMysteriousKittenChaseLeftAreaDeadEndPath

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 505 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftAreaDeadEndPath`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCBeginLeft`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea](UAFMysteriousKittenChaseLeftArea.md) (option: "Left Path")
  - [UAFMysteriousKittenChaseLeftAreaDeadEndPathDead](UAFMysteriousKittenChaseLeftAreaDeadEndPathDead.md) (option: "Return to previous path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCBeginLeft
```

Variables / flags checked: `$option`

## Text shown

> You continue trudging this path.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_a_route` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_a_route.png`

## Player options

- **"Move leftward"** (`UAFMysteriousKittenChaseAreaCBeginLeftDeadEnd`)
  - Leads to: [UAFMysteriousKittenChaseLeftAreaDeadEndPathDead](UAFMysteriousKittenChaseLeftAreaDeadEndPathDead.md)
  - Availability: always shown
- **"Move rightward"** (`UAFMysteriousKittenChaseBeginLeft`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea](UAFMysteriousKittenChaseLeftArea.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_a_route
```
