# UAFNiaMultipleMission

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 877 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaMultipleMission`

## How it starts / trigger

- **Trigger:** `MHPostMissionListText`
- Fired by the game or the mod's Java code whenever `MHPostMissionListText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
$mh_count > 1
```

Variables / flags checked: `$id`, `$mh_count`

## Text shown

> "So, anything sounds good for you right now?" Prompts appear shortly after her explaination.
> OR
> "Pick one and I'll explain about them" Prompts appear shortly after her explaination.
> OR
> She quickly drags over the missions prompt to you after explaining as she is feeding Inna. "I'll be back to you in a sec, I'll have to do something, just pick one you are interested in"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
