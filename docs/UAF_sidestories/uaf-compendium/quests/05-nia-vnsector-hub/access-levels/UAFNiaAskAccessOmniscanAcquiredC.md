# UAFNiaAskAccessOmniscanAcquiredC

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 835 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessOmniscanAcquiredC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskAccessOmniscanDone`.
- **Reached from:**
  - [UAFNiaAskAccessOmniscanAcquiredB](UAFNiaAskAccessOmniscanAcquiredB.md) (option: "Thank her")

## Conditions and variables checked

```
$option == UAFNiaAskAccessOmniscanDone
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
ShowPersonVisual
```
