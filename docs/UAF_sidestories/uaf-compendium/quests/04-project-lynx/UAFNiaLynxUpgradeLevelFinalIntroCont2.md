# UAFNiaLynxUpgradeLevelFinalIntroCont2

_Quest line: Project Lynx upgrades and final mission · rules.csv row 664 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalIntroCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageFinalIntroCont2`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalIntroCont1](UAFNiaLynxUpgradeLevelFinalIntroCont1.md) (option: ""From the looks of it, you hid the Lynx well."")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageFinalIntroCont2
```

Variables / flags checked: `$option`

## Text shown

> "Untrue. I just couldn't let it go. I kept working, kept hoping... banking on the slim probability that perhaps one day she would soar." Again, she steels herself.
>
> "We cannot let Cohen leave with our data. I think I can speak for the team that built her when I say that no one would want her falling into malicious hands." She looks straight into your eyes with grim determination.
>
> "That's why captain $playerName, I am asking for your help once more. Please, retrieve the data."

## Images shown

_No image change._

## Player options

- **""Alright, I'll hunt him down. Tell me his location.""** (`UAFNiaLynxUpgradeStageFinalIntroCont3`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalIntroCont3](UAFNiaLynxUpgradeLevelFinalIntroCont3.md)
  - Availability: always shown

## Full script

```
UAFNiaLynxUpgradeCMD spawnTheodoreTraitorFleet
```
