# UAFSolvyChatInitiator

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1430 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChatInitiator`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat`.
- **Reached from:**
  - [UAFSolvyChat](UAFSolvyChat.md) (option: "Initiate small talks")

## Conditions and variables checked

```
$option == UAFSolvyChat
$id == uaf_capt_solvernia
```

Variables / flags checked: `$id`, `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateSolvyChatOptions` → [UAFSolvyChat1](UAFSolvyChat1.md), [UAFSolvyChat2](UAFSolvyChat2.md), [UAFSolvyChat3](UAFSolvyChat3.md), [UAFSolvyHireGate](UAFSolvyHireGate.md), [UAFSolvyChatExit](UAFSolvyChatExit.md)

## Full script

```
FireAll PopulateSolvyChatOptions
```
