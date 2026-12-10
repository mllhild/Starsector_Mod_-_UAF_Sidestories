# VNSectorCancelInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 694 · [back to chart](README.md)_

## Event name (rules.csv id)

`VNSectorCancelInd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNSectorCancelMenu`.
- **Reached from:**
  - [VNSectorCancelOutInd](VNSectorCancelOutInd.md) (option: "Talk about something else")

## Conditions and variables checked

```
$option == UAF_VNSectorCancelMenu
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
