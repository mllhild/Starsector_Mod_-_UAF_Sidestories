# UAFQueenLeaveAlt

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1202 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenLeaveAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `cutCommLink`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$isPerson
$id == uaf_queen score:1000
$option == cutCommLink
```

Variables / flags checked: `$id`, `$isPerson`, `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`
- Sound/music: `UAFPlayDefaultMusic`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
UAFPlayDefaultMusic
EndConversation
```
