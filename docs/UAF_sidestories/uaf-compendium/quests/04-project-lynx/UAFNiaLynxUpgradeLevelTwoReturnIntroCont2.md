# UAFNiaLynxUpgradeLevelTwoReturnIntroCont2

_Quest line: Project Lynx upgrades and final mission · rules.csv row 656 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoReturnIntroCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelReturnIntroCont2`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoReturnIntroCont1](UAFNiaLynxUpgradeLevelTwoReturnIntroCont1.md) (option: ""This looks great!"")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelReturnIntroCont2
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.uafLynxUnlockedSecondAbility = true
```

## Text shown

> "Indeed. I'm quite sure it will be useful to you, captain. I would like to thank you again for your contributions to the further development of the Lynx. We are now truly nearing its completion..."
>
> For a brief instant, you think you see Nia gently smile at you. "I'll let you know if I need your help again. I'll see you again, captain." She sees you off with her usual polite smile.

## Images shown

_No image change._

## Player options

- **"Thank her and leave"** (`UAFLynxUpgradeLevelReturnIntroEnd`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoEnd](UAFNiaLynxUpgradeLevelTwoEnd.md)
  - Availability: always shown

## Full script

```
$global.uafLynxUnlockedSecondAbility = true
```
