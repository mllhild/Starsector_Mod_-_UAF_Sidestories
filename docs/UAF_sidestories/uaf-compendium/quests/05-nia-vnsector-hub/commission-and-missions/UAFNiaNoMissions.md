# UAFNiaNoMissions

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 874 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaNoMissions`

## How it starts / trigger

- **Trigger:** `ContactPreMissionListText`
- Fired by the game or the mod's Java code whenever `ContactPreMissionListText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
$mh_count <= 0
```

Variables / flags checked: `$id`, `$mh_count`

## Text shown

> "There are no available missions for you at the moment, try coming back later."
> OR
> You can see Nia is being distracted by something off-screen.
> "Ah, yeah, there are none at the moment, I'll inform you if I have anything"
>
> "Nya!"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTextHighlights "Nya!"
```
