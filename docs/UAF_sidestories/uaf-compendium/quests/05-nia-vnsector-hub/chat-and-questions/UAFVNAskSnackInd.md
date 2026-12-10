# UAFVNAskSnackInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 697 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskSnackInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
UAFRelationCheck ">" -1
```

Condition commands: `UAFRelationCheck`, `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""What's your favourite snack?""** (`UAFVNAskSnackOption`)
  - Leads to: [UAFVNAskSnackNia](UAFVNAskSnackNia.md), [UAFVNAskSnackAlexandra](UAFVNAskSnackAlexandra.md), [UAFVNAskSnackQueen](UAFVNAskSnackQueen.md), [UAFVNAskSnackRoboQueen](UAFVNAskSnackRoboQueen.md), [UAFVNAskSnackInari](UAFVNAskSnackInari.md), [UAFVNAskSnackGeneral](UAFVNAskSnackGeneral.md)
  - Availability: always shown

## Full script

```
(empty)
```
