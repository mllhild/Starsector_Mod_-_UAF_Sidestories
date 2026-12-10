# greetingUAFHostileStronger

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 6 · [back to chart](README.md)_

## Event name (rules.csv id)

`greetingUAFHostileStronger`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$faction.id == uaf
$entity.isHostile
$entity.relativeStrength >= 0
```

Variables / flags checked: `$entity.isHostile`, `$entity.relativeStrength`, `$faction.id`

Variables / flags set:

```
$entity.ignorePlayerCommRequests = true 1
```

## Text shown

> "Attention, hostile fleet - you are outnumbered and cannot win this fight. Surrender immediately or face the might of the Aurorian Navy."

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
$entity.ignorePlayerCommRequests = true 1
```
