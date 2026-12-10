# UAFNiaLynxUpgradeLevelFinalIntro

_Quest line: Project Lynx upgrades and final mission · rules.csv row 661 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageFinalIntro`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalPopulate](UAFNiaLynxUpgradeLevelFinalPopulate.md) (option: "Nia seems troubled by something")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageFinalIntro
```

Variables / flags checked: `$option`

## Text shown

> You ask Nia why she looks distressed. 
>
> She turns to you, a grim look on her face. "We have a situation. I received a report that someone snuck inside the fighter research facility at Nova Drive Yards. It appears that someone from our side went rogue, sabotaged the facility, and stole top-secret data and documents. Furthermore—" She pauses, lets out a heavy sigh, before giving you an uncharacteristically cold look.
>
> "Some of the stolen data involves Project Lynx. It holds the last piece necessary for us to complete the Lynx's final system."

## Images shown

_No image change._

## Player options

- **""Any leads about the identity of the thief?""** (`UAFNiaLynxUpgradeStageFinalIntroCont`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalIntroCont](UAFNiaLynxUpgradeLevelFinalIntroCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
