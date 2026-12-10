# UAFNiaNoMissionsSuspend

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 875 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaNoMissionsSuspend`

## How it starts / trigger

- **Trigger:** `ContactPreMissionListText`
- Fired by the game or the mod's Java code whenever `ContactPreMissionListText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
$mh_count <= 0
$mHub_contactSuspended
```

Variables / flags checked: `$id`, `$mHub_contactSuspended`, `$mh_count`

## Text shown

> "According to my files, there are no suitable mission that outsider like you might take right now." She said in stern voice.

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
