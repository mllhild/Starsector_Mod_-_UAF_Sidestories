# UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 570 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathwayDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway.md) (option: "Right Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathwayDeadEnd
$player.UAFCatMinigameWingSolvPosterAcquire
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingSolvPosterAcquire`

## Text shown

> It's a dead end.
>
> There's nothing of value left here for you.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_down_intersection_proceed_deadend_log_acquired` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_down_intersection_proceed_deadend_log_acquired.png`

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathway`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_down_intersection_proceed_deadend_log_acquired
```
