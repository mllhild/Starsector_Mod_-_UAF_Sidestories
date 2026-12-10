# UAFTiltedDaggerPartOneWreckageMizukiOptionC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 127 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageMizukiOptionC`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont](UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont.md) (option: "Rush in and take her by surprise")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageMizukiOptionC
```

Variables / flags checked: `$option`

## Text shown

> You bolt into the hatch. Surprised, she begins to shift her aim to you as you enter, but you’re already on top of her, pinning her to the floor and grabbing the grenade from her. Your security crew finally comes in behind you, taking the grenade and reinserting the safety pin. "Ready to talk now?" You ask evenly.
>
> After giving you a piercing look, she wordlessly nods. You get off of her, allowing her to sit up.

## Images shown

_No image change._

## Player options

- **"You fill her in on why you’re here."** (`UAFTiltedDaggerPartOneWreckageMizukiOptionConverge`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiConverge](UAFTiltedDaggerPartOneWreckageMizukiConverge.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_mizuki COOPERATIVE 5
#UAFVN SpendStoryPoints 2
#PlayCustomSFX SFXStoryPointsSpent
```
