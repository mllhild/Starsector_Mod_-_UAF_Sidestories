# UAFMayuHire

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1302 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHire`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_mayu
#Commission hasFactionCommission
$global.UAFRedFlagEventMet
!$global.MayuHiredIntro
!$global.MayuHired
```

Variables / flags checked: `$global.MayuHired`, `$global.MayuHiredIntro`, `$global.UAFRedFlagEventMet`, `$id`, `$isPerson`

Condition commands: `#Commission`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask her how she knows your comms ID"** (`UAFmayuAskWhy`)
  - Leads to: [UAFMayuHireIntro](UAFMayuHireIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor MayuAskWhy highlight
```
