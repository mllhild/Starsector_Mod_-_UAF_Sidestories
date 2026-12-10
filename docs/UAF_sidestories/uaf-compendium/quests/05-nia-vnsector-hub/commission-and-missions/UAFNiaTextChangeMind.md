# UAFNiaTextChangeMind

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 856 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaTextChangeMind`

## How it starts / trigger

- **Trigger:** `CMSNTextChangeMind`
- Fired by the game or the mod's Java code whenever `CMSNTextChangeMind` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria
```

Variables / flags checked: `$id`

## Text shown

> "Ah, okay, I always have a suspicion that you were not ready for it anyway, as long as nothing is signed you are not bound to anything, don't worry."
>
> "Anything else?"

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AdjustRepActivePerson NEUTRAL -1
```
