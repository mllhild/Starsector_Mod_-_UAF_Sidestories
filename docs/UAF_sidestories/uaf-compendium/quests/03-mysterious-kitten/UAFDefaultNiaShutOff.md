# UAFDefaultNiaShutOff

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 483 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultNiaShutOff`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:105
$entity.isHostile
```

Variables / flags checked: `$entity.isHostile`, `$id`

## Text shown

> Your queue ticket to direct line with administrator was rejected.
> OR
> Securities came into the Bureau and removed you from the premise.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
