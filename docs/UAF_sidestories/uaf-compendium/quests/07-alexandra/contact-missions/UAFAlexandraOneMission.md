# UAFAlexandraOneMission

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 941 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraOneMission`

## How it starts / trigger

- **Trigger:** `ContactPreMissionListText`
- Fired by the game or the mod's Java code whenever `ContactPreMissionListText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
$mh_count == 1
$mh_firstInlineBlurb != null
$player.UAFNiaRecommendation
```

Variables / flags checked: `$id`, `$mh_count`, `$mh_firstInlineBlurb`, `$player.UAFNiaRecommendation`

Variables / flags set:

```
$mh_doNotPrintBlurbs = true 0
```

## Text shown

> "Well, I do have a mission for you, if you are really bored with mining that is."
> OR
> "There is one I have in our backlog, you might want to take it."
> OR
> "Let me see.."
>
> She opens her holopad and scrolls through hundreds of documents. "Ah, this one, I have this one if you want."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
$mh_doNotPrintBlurbs = true 0
```
