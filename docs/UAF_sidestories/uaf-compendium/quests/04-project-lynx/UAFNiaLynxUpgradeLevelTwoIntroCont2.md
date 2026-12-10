# UAFNiaLynxUpgradeLevelTwoIntroCont2

_Quest line: Project Lynx upgrades and final mission · rules.csv row 625 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoIntroCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoIntroCont2`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoIntroCont1](UAFNiaLynxUpgradeLevelTwoIntroCont1.md) (option: ""Where can I find her?"")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoIntroCont2
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLynxUpgradeLevelTwoIntro = true
```

## Text shown

> "Currently, she resides in Nova Drive Yards located in this star system. I'll also give you her comms channel ID." A notification chimes in your TriPad as Nia sends you the contact ident hash.
>
> "Once you receive the data I need from her, return to me and I'll handle the rest." She pauses for a second. "I think that will be all, captain. I'll see you again."

Extra text added by script:

```
AddTextSmall "You must head to Nova Drive Yards next." gray
```

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`UAFNiaLynxUpgradeStageTwoIntroContEnd`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoIntroEnd](UAFNiaLynxUpgradeLevelTwoIntroEnd.md)
  - Availability: always shown

## Full script

```
$global.UAFLynxUpgradeLevelTwoIntro = true
SetTextHighlights "Nova Drive Yards"
SetPersonHidden uaf_random_scientist_lynx false
AddTextSmall "You must head to Nova Drive Yards next." gray
```
