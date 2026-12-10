# UAFNiaAfterRegardsA1

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1487 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAfterRegardsA1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaToldHiNormal`.
- **Reached from:**
  - [UAFNiaAfterRegardsA](UAFNiaAfterRegardsA.md) (option: "She seemed to be doing fine.")

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == UAFNiaToldHiNormal
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$player.UAFNiaToldHiDone = true
$player.UAFNiaSentRegardsReport = true
```

## Text shown

> "I am glad to hear that, I was afraid being the fleet commander of her own battlegroup fleet might be taxing to her. After all, she still feels like a child to me, however it may seem to other people. I used to be on that ship you know? That's how the ship was named after me!" the administrator giggles after she says that, looking like a mother thats proud of her daughter.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
$player.UAFNiaToldHiDone = true
AdjustRepActivePerson COOPERATIVE 5
FireAll PopulateOptions
$player.UAFNiaSentRegardsReport = true
```
