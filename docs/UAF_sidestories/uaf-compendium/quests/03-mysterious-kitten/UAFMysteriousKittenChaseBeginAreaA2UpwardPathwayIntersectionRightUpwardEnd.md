# UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 575 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight.md) (option: "Upward Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd
```

Variables / flags checked: `$option`

## Text shown

> Finally, after traversing the maze-like alleyway, you spot the elusive creature.
>
> Fortunately, it seems that it's not aware of your presence. Something else has grabbed its attention. This is your chance to catch it.

Extra text added by script:

```
AddTextSmall "Note: If you continue forward, this will end the minigame sequence." bad
```

## Images shown

- Illustration `uaf_cat_encounter_route_a_second_fork_top_end` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_a_second_fork_top_end.png`

## Player options

- **"Attempt to catch it"** (`UAFMysteriousKittenChaseEnd`)
  - Leads to: [UAFMysteriousKittenChaseEndStart](UAFMysteriousKittenChaseEndStart.md)
  - Availability: always shown
- **"Go back (Return to previous path)"** (`UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight`)
  - Leads to: [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_route_a_second_fork_top_end
UAFCatMiniGameBPGacha setConfirmationOptionCatMiniGameBPSP
AddTextSmall "Note: If you continue forward, this will end the minigame sequence." bad
```
