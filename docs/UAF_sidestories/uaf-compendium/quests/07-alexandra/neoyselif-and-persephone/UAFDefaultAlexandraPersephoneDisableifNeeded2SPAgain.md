# UAFDefaultAlexandraPersephoneDisableifNeeded2SPAgain

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1133 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneDisableifNeeded2SPAgain`

## How it starts / trigger

- **Trigger:** `UAFDefaultAlexandraPersephoneRecruitDisable2Again`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain](UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain.md) (script: "FireBest UAFDefaultAlexandraPersephoneRecruitDisable2Again")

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
