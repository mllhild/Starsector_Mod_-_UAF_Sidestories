# UAFNiaAfterRegardsA2

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1488 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAfterRegardsA2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaToldHiSpill`.
- **Reached from:**
  - [UAFNiaAfterRegardsA](UAFNiaAfterRegardsA.md) (option: "She was looking flustered.")

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == UAFNiaToldHiSpill
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$player.UAFNiaToldHiDone = true
$player.UAFNiaSentRegardsReport = true
```

## Text shown

> "She does?" the administrator looks at you and chuckles shortly after. "Hahah.. I guess she is still the same kid that I raised. Thank you, I'm sure you already know we are both busy and rarely have time to meet each other. Being in charge of this station turned me into a busy woman with no time for herself."
>
> "I am glad that she hasn't change despite even after so long since I met her." she smiles contently, seeming to be happy hearing what you told her.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
$player.UAFNiaToldHiDone = true
AdjustRepActivePerson COOPERATIVE 15
FireAll PopulateOptions
$player.UAFNiaSentRegardsReport = true
```
