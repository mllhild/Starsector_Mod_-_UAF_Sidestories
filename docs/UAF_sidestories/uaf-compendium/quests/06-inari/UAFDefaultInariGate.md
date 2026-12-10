# UAFDefaultInariGate

_Quest line: Inari conversations · rules.csv row 882 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariGate`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_inari score:100
!$player.UAFNiaRecommendation
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation`

## Text shown

> "Access denied, we are currently limiting contact with unknown spacefarer, for more information please visit "Aurora Diplomatic Bureau"."
>
> Someone said from the other end of the speaker.

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
EndConversation
```
