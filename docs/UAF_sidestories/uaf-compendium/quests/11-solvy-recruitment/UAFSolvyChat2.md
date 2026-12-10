# UAFSolvyChat2

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1437 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat2`

## How it starts / trigger

- **Trigger:** `PopulateSolvyChatOptions`
- **Reached from:**
  - [UAFSolvyChatInitiator](UAFSolvyChatInitiator.md) (script: "FireAll PopulateSolvyChatOptions")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
!$player.UAFUsedSolvyChat2
#UAFRelationCheck "<" 11
```

Variables / flags checked: `$id`, `$player.UAFUsedSolvyChat2`

Condition commands: `#UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""What's your favorite snack?""** (`UAFSolvyChat2Opt`)
  - Leads to: [UAFSolvyChat2Response](UAFSolvyChat2Response.md)
  - Availability: always shown

## Full script

```
(empty)
```
