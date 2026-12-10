# UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 569 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathwayDeadEndLogAcquire`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd.md) (option: "Pick up the tattered poster")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathwayDeadEndLogAcquire
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFCatMinigameWingSolvPosterAcquire = true
```

## Text shown

> Upon closer inspection, while tattered, the quality of the poster is still clear enough to display the person who seemed uncomfortably pointing at the viewer.
>
> You try your best to discern who is in the poster. Is it a familiar face? It appears to be some sort of recruitment poster and the woman presented there looks embarrassed. Whoever it is, she must be popular in the Federation.
>
> The worn-out poster has no value to you but for some inexplicable reason, your hands roll it up before sliding it into your pocket.

Extra text added by script:

```
AddTextSmall "You have acquired a worn-out recruitment poster." good
```

## Images shown

- Illustration `uaf_cat_encounter_solvy_wornout_poster` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_solvy_wornout_poster.png`
- Sound/music: `PlayCustomSFX SFXGood`

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseBeginAreaA2DownwardRightPathway`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_solvy_wornout_poster
$player.UAFCatMinigameWingSolvPosterAcquire = true
AddTextSmall "You have acquired a worn-out recruitment poster." good
#AddTextSmall "Prepare for consequences." bad
PlayCustomSFX SFXGood
```
