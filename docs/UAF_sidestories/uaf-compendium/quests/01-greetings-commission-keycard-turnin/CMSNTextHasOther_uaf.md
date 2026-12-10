# CMSNTextHasOther_uaf

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 15 · [back to chart](README.md)_

## Event name (rules.csv id)

`CMSNTextHasOther_uaf`

## How it starts / trigger

- **Trigger:** `CMSNTextHasOther`
- Fired by the game or the mod's Java code whenever `CMSNTextHasOther` runs and the conditions below are true.

## Conditions and variables checked

```
$faction.id == uaf
$id == uaf_niaauroria
```

Variables / flags checked: `$faction.id`, `$id`

## Text shown

> "Your file mention a current association with $theOtherCommissionFaction, and frankly there is no way we would ever work with someone that has such obvious ties to another authority."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
