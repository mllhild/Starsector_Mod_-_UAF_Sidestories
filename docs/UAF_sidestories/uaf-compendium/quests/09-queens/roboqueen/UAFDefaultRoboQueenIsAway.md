# UAFDefaultRoboQueenIsAway

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1167 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultRoboQueenIsAway`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_roboqueen score:100
!$player.UAFQueenRecommendation
```

Variables / flags checked: `$id`, `$player.UAFQueenRecommendation`

## Text shown

> AER-1A is busy managing this station. Currently, the automata administrator is disinterested in you.
> OR
> Various automata androids can be seen among the administrators. However, you can't reach the main automata administrator.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
EndConversation
```
