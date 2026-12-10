# UAFNiaAskPardonCancel

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 870 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskPardonCancel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskPardonOptCancel`.
- **Reached from:**
  - [UAFNiaAskPardon2](UAFNiaAskPardon2.md) (option: "Nevermind..")

## Conditions and variables checked

```
$option == UAFNiaAskPardonOptCancel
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
