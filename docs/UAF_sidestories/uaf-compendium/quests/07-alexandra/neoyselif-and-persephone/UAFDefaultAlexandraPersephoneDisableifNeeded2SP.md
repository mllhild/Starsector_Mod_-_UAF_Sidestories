# UAFDefaultAlexandraPersephoneDisableifNeeded2SP

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1114 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneDisableifNeeded2SP`

## How it starts / trigger

- **Trigger:** `UAFDefaultAlexandraPersephoneRecruitDisable2`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackAnswered](UAFDefaultAlexandraPersephoneAlexBackAnswered.md) (script: "FireBest UAFDefaultAlexandraPersephoneRecruitDisable2")

## Conditions and variables checked

```
!UAFPlayerFleet checkStoryPoint 2
$id == uaf_alexandra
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
SetTooltip UAFDefaultAlexandraPersephoneRecruitChoiceA "You do not have enough story points."
SetEnabled UAFDefaultAlexandraPersephoneRecruitChoiceA false
```
