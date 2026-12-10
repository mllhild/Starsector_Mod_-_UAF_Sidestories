# UAFddroPrintHostilesText

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 955 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFddroPrintHostilesText`

## How it starts / trigger

- **Trigger:** `OpenInteractionDialog`
- Fired by the game or the mod's Java code whenever `OpenInteractionDialog` runs and the conditions below are true.

## Conditions and variables checked

```
$uaf_ddro_target score:1000
IsSeenByAnyFleet
Call $ddro_ref updateData
```

Variables / flags checked: `$ddro_ref`, `$uaf_ddro_target`

Condition commands: `Call`, `IsSeenByAnyFleet`

## Text shown

> Your $shipOrFleet was recently detected - or is currently being tracked by - a nearby fleet, and dropping off the item at the specified location is extremely inadvisable.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
```
