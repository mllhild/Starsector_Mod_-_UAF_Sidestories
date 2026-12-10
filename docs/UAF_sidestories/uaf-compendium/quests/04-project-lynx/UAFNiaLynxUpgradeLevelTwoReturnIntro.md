# UAFNiaLynxUpgradeLevelTwoReturnIntro

_Quest line: Project Lynx upgrades and final mission · rules.csv row 653 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoReturnIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelReturnIntro`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoReturnPopulate](UAFNiaLynxUpgradeLevelTwoReturnPopulate.md) (option: ""I got what you asked for from Nova Drive Yards."")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelReturnIntro
```

Variables / flags checked: `$option`

## Text shown

> You explain to her what happened at Nova Drive Yards. "She really does quick work, even now." She smiles, seemingly lost in a memory.
>
> "Send me the Lynx and the black box. I need to calibrate the program first before I integrate it."

## Images shown

_No image change._

## Player options

- **"Send the black box and the Lynx"** (`UAFLynxUpgradeLevelReturnIntroCont`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoReturnIntroCont](UAFNiaLynxUpgradeLevelTwoReturnIntroCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
