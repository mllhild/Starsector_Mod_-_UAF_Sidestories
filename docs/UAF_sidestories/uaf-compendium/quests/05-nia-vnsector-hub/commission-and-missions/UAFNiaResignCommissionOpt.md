# UAFNiaResignCommissionOpt

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 844 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaResignCommissionOpt`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
Commission hasFactionCommission
```

Variables / flags checked: `$id`

Condition commands: `Commission`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I'd like to resign my United Aurora Federation commission""** (`cmsn_resignCommission`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
(empty)
```
