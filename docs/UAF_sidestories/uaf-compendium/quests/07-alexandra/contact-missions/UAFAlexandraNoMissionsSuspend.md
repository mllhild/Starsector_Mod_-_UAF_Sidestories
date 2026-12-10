# UAFAlexandraNoMissionsSuspend

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 940 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraNoMissionsSuspend`

## How it starts / trigger

- **Trigger:** `ContactPreMissionListText`
- Fired by the game or the mod's Java code whenever `ContactPreMissionListText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
$mh_count <= 0
$player.UAFNiaRecommendation
$mHub_contactSuspended
```

Variables / flags checked: `$id`, `$mHub_contactSuspended`, `$mh_count`, `$player.UAFNiaRecommendation`

## Text shown

> "None."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
