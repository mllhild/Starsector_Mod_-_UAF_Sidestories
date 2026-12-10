# UAFNiaAskAccessCancelSelect

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 795 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessCancelSelect`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAccessNevermind`.
- **Reached from:**
  - [UAFNiaAskAccessCancel](UAFNiaAskAccessCancel.md) (option: "Nevermind")
  - [UAFNiaAskAccessOmniscan2](UAFNiaAskAccessOmniscan2.md) (option: ""Nevermind."")

## Conditions and variables checked

```
$option == UAFAskAccessNevermind
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
FireAll UAF_PopulateVNSector
```
