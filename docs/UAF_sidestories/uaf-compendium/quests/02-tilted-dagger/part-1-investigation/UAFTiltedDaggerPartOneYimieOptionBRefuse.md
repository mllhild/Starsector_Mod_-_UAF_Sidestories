# UAFTiltedDaggerPartOneYimieOptionBRefuse

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 51 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieOptionBRefuse`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieOptionB_Refuse`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieOptionB](UAFTiltedDaggerPartOneYimieOptionB.md) (option: "Politely refuse")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieOptionB_Refuse
```

Variables / flags checked: `$option`

## Text shown

> She puts her hand back down and you see a look of disappointment in her eyes.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_YimieOptionB_Continue`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionBContinue](UAFTiltedDaggerPartOneYimieOptionBContinue.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_yimie HOSTILE -3
```
