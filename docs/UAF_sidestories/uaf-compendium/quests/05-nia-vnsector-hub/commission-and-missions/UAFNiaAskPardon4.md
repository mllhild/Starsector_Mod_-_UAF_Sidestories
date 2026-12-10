# UAFNiaAskPardon4

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 869 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskPardon4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskPardonOpt3`.
- **Reached from:**
  - [UAFNiaAskPardon3](UAFNiaAskPardon3.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFNiaAskPardonOpt3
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
