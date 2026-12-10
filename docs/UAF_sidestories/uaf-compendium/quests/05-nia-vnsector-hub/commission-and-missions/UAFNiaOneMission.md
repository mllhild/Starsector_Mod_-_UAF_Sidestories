# UAFNiaOneMission

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 876 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaOneMission`

## How it starts / trigger

- **Trigger:** `ContactPreMissionListText`
- Fired by the game or the mod's Java code whenever `ContactPreMissionListText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
$mh_count == 1
$mh_firstInlineBlurb != null
```

Variables / flags checked: `$id`, `$mh_count`, `$mh_firstInlineBlurb`

Variables / flags set:

```
$mh_doNotPrintBlurbs = true 0
```

## Text shown

> "That's one mission available, you might want to take it." Nia said as the prompt appears on your screen.
> OR
> "Just in time for this mission, you are lucky." Nia drags over the mission details to you, allowing you to see the detail if you wish to.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
$mh_doNotPrintBlurbs = true 0
```
