# UAFAlexandraMultipleMission

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 942 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraMultipleMission`

## How it starts / trigger

- **Trigger:** `MHPostMissionListText`
- Fired by the game or the mod's Java code whenever `MHPostMissionListText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
$mh_count > 1
$player.UAFNiaRecommendation
```

Variables / flags checked: `$id`, `$mh_count`, `$player.UAFNiaRecommendation`

## Text shown

> "Missions, huh? let me check first.." She opens her holopad and appears to be contacting someone, after a while, she is back at you.
>
> "I spoke to my assistant, there are missions available to you."
> OR
> "Oh, I do have some missions for you, lets see.."
> OR
> "What a coincidence, I was about to give you these missions anyway since we are mostly busy with this month's production, here are your available missions."
>
> She sends you the mission brief to your holopad before explaining.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
