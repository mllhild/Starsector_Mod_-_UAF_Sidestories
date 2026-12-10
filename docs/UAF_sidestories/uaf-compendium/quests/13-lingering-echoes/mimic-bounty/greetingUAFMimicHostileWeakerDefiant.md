# greetingUAFMimicHostileWeakerDefiant

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1712 · [back to chart](README.md)_

## Event name (rules.csv id)

`greetingUAFMimicHostileWeakerDefiant`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$faction.id == uaf_mimic
$entity.isHostile
$entity.relativeStrength < 0
$entity.weakerThanPlayerButHolding
```

Variables / flags checked: `$entity.isHostile`, `$entity.relativeStrength`, `$entity.weakerThanPlayerButHolding`, `$faction.id`

Variables / flags set:

```
$entity.ignorePlayerCommRequests = true 1
```

## Text shown

> "▐▐????▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐?"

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
