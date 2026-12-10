# UAFBarLingeringEchoesPreEncounterDialog

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1635 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesPreEncounterDialog`

## How it starts / trigger

- **Trigger:** `UAFLingeringEchoes_AnomalyPreEncounter`
- Fired by the game or the mod's Java code whenever `UAFLingeringEchoes_AnomalyPreEncounter` runs and the conditions below are true.

## Conditions and variables checked

```
!$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated
```

Variables / flags checked: `$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated`

## Text shown

> You receive an incoming transmission from Commodore Lyora. She is requesting to establish a comm link.

## Images shown

_No image change._

## Player options

- **"Accept the comm link request"** (`UAFLingeringEchoes_PreBattleDialogContinue`)
  - Leads to: [UAFBarLingeringEchoesPreEncounterDialogCont](UAFBarLingeringEchoesPreEncounterDialogCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
