# UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 555 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaAUpwardPathDeadEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPath](UAFMysteriousKittenChaseRightAreaStartUpwardPath.md) (option: "Upward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaAUpwardPathDeadEnd
UAFVN Random 30 100
$player.UAFCatMinigameWingSolvPosterAcquire
!$player.UAFCatMinigameWingSolvEncounter
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingSolvEncounter`, `$player.UAFCatMinigameWingSolvPosterAcquire`

Condition commands: `UAFVN`

## Text shown

> It's a dead end. But suddenly, you feel a presence behind you. You turn around to confirm your suspicion.

## Images shown

- Illustration `uaf_cat_encounter_route_b_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_b_deadend.png`

## Player options

- **"Turn around slowly"** (`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_b_deadend
```
