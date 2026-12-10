# UAFSolvyChat

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1429 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$player.UAFNiaSentRegardsReport
!$player.UAFHasInitiatedSmallTalk
UAFRelationCheck ">" 0
```

Variables / flags checked: `$id`, `$player.UAFHasInitiatedSmallTalk`, `$player.UAFNiaSentRegardsReport`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Initiate small talks"** (`UAFSolvyChat`)
  - Leads to: [UAFSolvyChatInitiator](UAFSolvyChatInitiator.md)
  - Availability: always shown

## Full script

```
(empty)
```
