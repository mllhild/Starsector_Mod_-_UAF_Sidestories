# UAFNiaContactPrintAcceptText

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 878 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaContactPrintAcceptText`

## How it starts / trigger

- **Trigger:** `ContactPrintAcceptText`
- Fired by the game or the mod's Java code whenever `ContactPrintAcceptText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
```

Variables / flags checked: `$id`

## Text shown

> "Alright, hopefully you can do it well, $playerName."
> OR
> "Don't disappoint me, alright?"
> OR
> "Well, that's one headache off of me" Nia smiles as you picked the missions.
> OR
> "I'll be back to these paperwork then, try not to mess up badly." Nia said as her gaze slowly back to her paperwork after you accepted the mission.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
