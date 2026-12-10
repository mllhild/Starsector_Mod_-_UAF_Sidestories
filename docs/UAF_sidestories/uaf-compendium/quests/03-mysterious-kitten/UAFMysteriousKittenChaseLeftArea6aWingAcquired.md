# UAFMysteriousKittenChaseLeftArea6aWingAcquired

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 538 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea6aWingAcquired`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathItem`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md) (option: "Left Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathItem
$player.UAFCatMinigameWingBPAcquire
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingBPAcquire`

## Text shown

> It's a dead end.
>
> Nope, there's only trash here.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_top_left_deadend_item_acquired` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_top_left_deadend_item_acquired.png`

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_top_left_deadend_item_acquired
```
