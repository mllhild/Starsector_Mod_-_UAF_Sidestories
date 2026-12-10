# UAFSolvyChatExitDone

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1457 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChatExitDone`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChatDone`.
- **Reached from:**
  - [UAFSolvyChatExit](UAFSolvyChatExit.md) (option: ""Nevermind."")

## Conditions and variables checked

```
$option == UAFSolvyChatDone
$id == uaf_capt_solvernia
```

Variables / flags checked: `$id`, `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
