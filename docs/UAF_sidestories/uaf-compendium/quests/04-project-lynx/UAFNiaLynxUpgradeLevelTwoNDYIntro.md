# UAFNiaLynxUpgradeLevelTwoNDYIntro

_Quest line: Project Lynx upgrades and final mission · rules.csv row 631 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYIntro`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYPopulate](UAFNiaLynxUpgradeLevelTwoNDYPopulate.md) (option: "Send her the introductory letter and data chip")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYIntro
```

Variables / flags checked: `$option`

## Text shown

> She looks at you with extreme suspicion. You see her look off screen, no doubt reading Nia's message. "Hmm… Nia Aurora and—" She mumbles in a low voice. "The Lynx! It appears that Christine has resumed its development."
>
> As if on cue, someone hands the data chip to her. Your crew's delivery was a success. $personFirstName circles her thumb around its surface, a complicated look on her face. "I understand now why Christine sent you to me."

## Images shown

_No image change._

## Player options

- **""Christine?""** (`UAFNiaLynxUpgradeStageTwoNDYIntroCont`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYIntroCont](UAFNiaLynxUpgradeLevelTwoNDYIntroCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
