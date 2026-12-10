# UAFDefaultAlexandraPersephoneDisableifNeeded2Again

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1132 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneDisableifNeeded2Again`

## How it starts / trigger

- **Trigger:** `UAFDefaultAlexandraPersephoneRecruitDisable2Again`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain](UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain.md) (script: "FireBest UAFDefaultAlexandraPersephoneRecruitDisable2Again")

## Conditions and variables checked

```
$player.credits < 75000
$id == uaf_alexandra
```

Variables / flags checked: `$id`, `$player.credits`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFDefaultAlexandraPersephoneRecruitChoiceAgainA "You do not have enough credits."
SetEnabled UAFDefaultAlexandraPersephoneRecruitChoiceAgainA false
```
