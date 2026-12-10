# UAFNiaLynxUpgradeLevelTwoIntro

_Quest line: Project Lynx upgrades and final mission · rules.csv row 622 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoIntro`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoPopulate](UAFNiaLynxUpgradeLevelTwoPopulate.md) (option: "Nia wants to discuss the development of the Lynx")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoIntro
```

Variables / flags checked: `$option`

## Text shown

> "It appears that leaving the Lynx in your hands was indeed the best decision."
>
> "Well then, I'll get straight to the topic I want to discuss."

## Images shown

_No image change._

## Player options

- **""Is it about the Lynx's next ability?""** (`UAFNiaLynxUpgradeStageTwoIntroCont`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoIntroCont](UAFNiaLynxUpgradeLevelTwoIntroCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
