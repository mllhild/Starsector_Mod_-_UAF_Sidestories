# UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 544 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginMidDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseMiddleAreaPath](UAFMysteriousKittenChaseMiddleAreaPath.md) (option: "Move upward")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginMidDeadEnd
UAFVN Random 20 100
!$player.UAFCatMinigameWingSophiaEncounter
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingSophiaEncounter`

Condition commands: `UAFVN`

## Text shown

> It's a dead end. But something isn't right. It's eerily quiet. You are now fully aware that this part of the alley is secluded away from the main foot traffic of the station.
>
> As soon as you turn around, a female voice calls out to you, "H-Hello, $playerName." Someone is standing below the lamp post and is slowly approaching you.

## Images shown

- Illustration `uaf_cat_encounter_route_b_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b_deadend.png`

## Player options

- **""Who are you? Why do you know my name!?""** (`UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont`)
  - Leads to: [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b_deadend
```
