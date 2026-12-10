# UAFTiltedDaggerPartOneWreckageMizukiOptionB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 122 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageMizukiOptionB`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont](UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont.md) (option: ""Just drop the grenade and we'll talk."")
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionA](UAFTiltedDaggerPartOneWreckageMizukiOptionA.md) (option: ""Just drop the grenade and we'll talk."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageMizukiOptionB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartOneWreckageInteraction = true
```

## Text shown

> "Hah, alright… sure. What else do I gotta lose?" Your salvagers prep the door just in case as one of your security team approaches the hatch, gun raised. Right as he crosses the threshold, two gunshots ring out and he drops dead, followed by a grenade sailing out of the hatch. Expecting this, your security detail swiftly hurls the explosive back inside the armory, and your salvagers are barely able to get the door back in place before an explosion rocks the ship.
>
> The vacuum of space seals the armory door in place. Disappointed, you and your teams return to their search, but turn up nothing. A ping on your TriPad shows a system news headline reporting a pilot has been arrested for treason. With no evidence to the contrary or effective eyewitnesses, there is nothing you can do for Yimie.

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_uaf_grenade_explosion`

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_WreckageMizukiOptionBCont`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiOptionBCont](UAFTiltedDaggerPartOneWreckageMizukiOptionBCont.md)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartOneWreckageInteraction = true
SetTextHighlightColors bad
SetTextHighlights "a grenade sailing out of the hatch"
UAFModularSFXPlayer ui_uaf_grenade_explosion
RemoveCommodity crew 1
```
