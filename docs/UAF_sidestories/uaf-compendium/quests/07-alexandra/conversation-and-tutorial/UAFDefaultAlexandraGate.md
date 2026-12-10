# UAFDefaultAlexandraGate

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 895 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraGate`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
!$player.UAFNiaRecommendation
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation`

## Text shown

> "Access denied, direct communication to the administrator of this regional station is restricted, for more information please visit Aurora Diplomatic Bureau."
>
> Your request to speak to the administrator of this station has been rejected, you probably need to go to the bureau office they mentioned earlier and get some sort of permit.

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
EndConversation
```
