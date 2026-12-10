# UAFSolvyChatExit

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1456 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChatExit`

## How it starts / trigger

- **Trigger:** `PopulateSolvyChatOptions`
- **Reached from:**
  - [UAFSolvyChatInitiator](UAFSolvyChatInitiator.md) (script: "FireAll PopulateSolvyChatOptions")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
```

Variables / flags checked: `$id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Nevermind.""** (`UAFSolvyChatDone`)
  - Leads to: [UAFSolvyChatExitDone](UAFSolvyChatExitDone.md)
  - Availability: always shown

## Full script

```
SetShortcut UAFSolvyChatDone "ESCAPE"
```
