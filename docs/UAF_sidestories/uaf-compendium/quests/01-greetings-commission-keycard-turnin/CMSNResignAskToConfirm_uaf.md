# CMSNResignAskToConfirm_uaf

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 22 · [back to chart](README.md)_

## Event name (rules.csv id)

`CMSNResignAskToConfirm_uaf`

## How it starts / trigger

- **Trigger:** `CMSNResignAskToConfirm`
- Fired by the game or the mod's Java code whenever `CMSNResignAskToConfirm` runs and the conditions below are true.

## Conditions and variables checked

```
$faction.id == uaf
$id == uaf_niaauroria
```

Variables / flags checked: `$faction.id`, `$id`

## Text shown

> "Are you sure, Captain $playerName? Not everyone have the privilege to come up this far. The Royal Navy won't take this lightly and your privilege access will be stripped and limited."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
