# UAFMayuHireSecondTime

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1316 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireSecondTime`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_mayu
$global.UAFRedFlagEventMet
$global.MayuHiredIntro
!$global.MayuHired
```

Variables / flags checked: `$global.MayuHired`, `$global.MayuHiredIntro`, `$global.UAFRedFlagEventMet`, `$id`, `$isPerson`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask her skill set again"** (`UAFmayuAnswerOptionHire`)
  - Leads to: [UAFMayuHireIntroCont3](UAFMayuHireIntroCont3.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFmayuAnswerOptionHire highlight
```
