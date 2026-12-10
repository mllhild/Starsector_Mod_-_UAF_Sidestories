# UAFNiaAfterRegardsA3b

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1490 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAfterRegardsA3b`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaToldHiPraise`.
- **Reached from:**
  - [UAFNiaAfterRegardsA](UAFNiaAfterRegardsA.md) (option: "She is beautiful.")

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == UAFNiaToldHiPraise
UAFRelationCheck ">" 64
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$player.UAFNiaToldHiDone = true
$player.UAFNiaSentRegardsReport = true
```

## Text shown

> "Oh? interested in my daughter?" the administrator scoffs, Ina leapt onto the table and seems to be hissing at you.
>
> "Well, I guess she does take some good gene from her mother, huh? She is indeed on the ripe age to be having someone special and close to her, though I don't have a good candidate for her yet." she looks at you again after petting on Inna's soft fur, calming her down as if she's analyzing you. "I can recommend you to her if you are interested, you've been doing us all a favour here after all. But I sternly warn you to not broke her heart." She took a long pause. "If you are interested, that is - plus there is no telling if she will fall for you, right? As her mother, I can only pave her the way." she smiles faintly at you.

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
