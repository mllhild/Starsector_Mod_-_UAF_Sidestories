# UAFMysteriousKittenChaseLeftAreaDeadEndPathDead

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 506 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftAreaDeadEndPathDead`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCBeginLeftDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftAreaDeadEndPath](UAFMysteriousKittenChaseLeftAreaDeadEndPath.md) (option: "Move leftward")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCBeginLeftDeadEnd
```

Variables / flags checked: `$option`

## Text shown

> It's a dead end.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_a_route_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_a_route_deadend.png`

## Player options

- **"Return to previous path"** (`UAFMysteriousKittenChaseAreaCBeginLeft`)
  - Leads to: [UAFMysteriousKittenChaseLeftAreaDeadEndPath](UAFMysteriousKittenChaseLeftAreaDeadEndPath.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_a_route_deadend
```
