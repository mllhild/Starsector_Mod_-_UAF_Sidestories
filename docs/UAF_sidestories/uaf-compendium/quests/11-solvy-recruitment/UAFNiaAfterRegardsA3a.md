# UAFNiaAfterRegardsA3a

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1489 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAfterRegardsA3a`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaToldHiPraise`.
- **Reached from:**
  - [UAFNiaAfterRegardsA](UAFNiaAfterRegardsA.md) (option: "She is beautiful.")

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == UAFNiaToldHiPraise
UAFRelationCheck "<" 65
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$player.UAFNiaToldHiDone = true
$player.UAFNiaSentRegardsReport = true
```

## Text shown

> "Now now, I get that my daughter can enchant spacefaring adventurers such as you, $playerName, but don't get the wrong idea, okay?" the administrator face changes slightly as she seems to be back into her serious persona.
>
> "Anyway, anything I can help with?"

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
$player.UAFNiaToldHiDone = true
AdjustRepActivePerson NEUTRAL -5
FireAll PopulateOptions
$player.UAFNiaSentRegardsReport = true
```
