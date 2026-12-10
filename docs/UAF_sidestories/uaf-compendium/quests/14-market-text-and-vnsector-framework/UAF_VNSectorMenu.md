# UAF_VNSectorMenu

_Quest line: Market flavour text and VNSector framework · rules.csv row 1742 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAF_VNSectorMenu`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Setup`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$option == UAF_VNS_Setup
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
FireAll UAF_PopulateVNSector
```
