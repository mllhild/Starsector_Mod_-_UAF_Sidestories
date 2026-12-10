# UAFNiaLynxUpgradeLevelTwoIntroCont

_Quest line: Project Lynx upgrades and final mission · rules.csv row 623 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoIntroCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoIntroCont`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoIntro](UAFNiaLynxUpgradeLevelTwoIntro.md) (option: ""Is it about the Lynx's next ability?"")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoIntroCont
```

Variables / flags checked: `$option`

## Text shown

> Nia's eyes crinkle in amusement. "You are correct. But unlike the first one, you will need to do more legwork."
>
> Nia taps her console. "I need you to meet an old colleague of mine. She holds the key to unlocking the next of the Lynx's abilities. She's a former colleague, one of the researchers I worked with in the past."

## Images shown

_No image change._

## Player options

- **""I see. So, I just need to meet her?""** (`UAFNiaLynxUpgradeStageTwoIntroCont1`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoIntroCont1](UAFNiaLynxUpgradeLevelTwoIntroCont1.md)
  - Availability: always shown

## Full script

```
(empty)
```
