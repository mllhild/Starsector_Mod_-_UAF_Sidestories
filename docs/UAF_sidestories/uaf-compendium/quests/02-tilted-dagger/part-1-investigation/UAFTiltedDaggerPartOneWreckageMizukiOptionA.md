# UAFTiltedDaggerPartOneWreckageMizukiOptionA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 118 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageMizukiOptionA`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont](UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont.md) (option: ""Commander Thompson sent us."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageMizukiOptionA
```

Variables / flags checked: `$option`

## Text shown

> The woman scoffs. "That wallflower sent you? Yeah and I'm the Queen of Yuria. Come in and die, if you dare." She says evenly. It seems like she thinks you’re one of the pirates.

## Images shown

_No image change._

## Player options

- **""She came to Lunamun chasing Captain Mizuki, now the MPs are searching for her for treason.""** (`UAFTiltedDaggerPartOne_WreckageMizukiOptionA1`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiOptionACont](UAFTiltedDaggerPartOneWreckageMizukiOptionACont.md)
  - Availability: always shown
- **""Just drop the grenade and we'll talk.""** (`UAFTiltedDaggerPartOne_WreckageMizukiOptionB`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiOptionB](UAFTiltedDaggerPartOneWreckageMizukiOptionB.md)
  - Availability: always shown

## Full script

```
(empty)
```
