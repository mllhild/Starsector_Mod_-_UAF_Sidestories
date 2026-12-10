# UAFNiaLynxUpgradeLevelFinalIntroCont4

_Quest line: Project Lynx upgrades and final mission · rules.csv row 666 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalIntroCont4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageFinalIntroCont4`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalIntroCont3](UAFNiaLynxUpgradeLevelFinalIntroCont3.md) (option: ""Got it, I'll be on my way."")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageFinalIntroCont4
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLynxUpgradeLevelFinalIntro = true
```

## Text shown

> "Thank you, captain. Good hunting."
>
> For once Nia does not give you her usual smile but a look of grim encouragement.

## Images shown

_No image change._

## Player options

- **"Cut the comm link and leave"** (`UAFNiaLynxUpgradeStageFinalIntroEnd`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalIntroEnd](UAFNiaLynxUpgradeLevelFinalIntroEnd.md)
  - Availability: always shown

## Full script

```
$global.UAFLynxUpgradeLevelFinalIntro = true
```
