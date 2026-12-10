# UAFAlexandraNoMissions

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 939 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraNoMissions`

## How it starts / trigger

- **Trigger:** `ContactPreMissionListText`
- Fired by the game or the mod's Java code whenever `ContactPreMissionListText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
$mh_count <= 0
$player.UAFNiaRecommendation
```

Variables / flags checked: `$id`, `$mh_count`, `$player.UAFNiaRecommendation`

## Text shown

> "There are no currently available missions, try another time, okay?"
> OR
> "We are currently focusing on metal production, try again next time, $playerName"
> OR
> "I have no task to give you at the moment... hmm.. what about mining?"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
