# UAFTiltedDaggerPartOneYimieOptionBShakehand

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 50 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieOptionBShakehand`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieOptionB_Shakehand`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieOptionB](UAFTiltedDaggerPartOneYimieOptionB.md) (option: "Shake her hand")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieOptionB_Shakehand
```

Variables / flags checked: `$option`

## Text shown

> You take her hand firmly and she gives you a pained yet earnest smile.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_YimieOptionB_Continue`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionBContinue](UAFTiltedDaggerPartOneYimieOptionBContinue.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_yimie COOPERATIVE 3
```
