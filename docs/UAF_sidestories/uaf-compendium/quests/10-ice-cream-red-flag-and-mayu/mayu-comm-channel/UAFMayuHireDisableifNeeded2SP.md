# UAFMayuHireDisableifNeeded2SP

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1309 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireDisableifNeeded2SP`

## How it starts / trigger

- **Trigger:** `UAFDefaultMayuRecruitDisable2`
- **Reached from:**
  - [UAFMayuHireIntroCont3](UAFMayuHireIntroCont3.md) (script: "FireBest UAFDefaultMayuRecruitDisable2")

## Conditions and variables checked

```
!UAFPlayerFleet checkStoryPoint 2
$id == uaf_mayu
```

Variables / flags checked: `$id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFmayuHireYes "Not enough story points."
SetEnabled UAFmayuHireYes false
```
