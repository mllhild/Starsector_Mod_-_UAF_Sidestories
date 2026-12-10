# UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 568 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathwayDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway.md) (option: "Right Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathwayDeadEnd
!$player.UAFCatMinigameWingSolvPosterAcquire
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingSolvPosterAcquire`

## Text shown

> It appears that you've met a dead end. After looking around, a peculiar worn-out poster piques your interest.

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_down_intersection_proceed_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_down_intersection_proceed_deadend.png`

## Player options

- **"Pick up the tattered poster"** (`UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathwayDeadEndLogAcquire`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire.md)
  - Availability: always shown
- **"Go back"** (`UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathway`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_down_intersection_proceed_deadend
```
