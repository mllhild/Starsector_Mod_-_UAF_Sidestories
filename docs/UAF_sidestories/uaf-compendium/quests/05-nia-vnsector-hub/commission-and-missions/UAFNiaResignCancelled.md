# UAFNiaResignCancelled

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 859 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaResignCancelled`

## How it starts / trigger

- **Trigger:** `CMSNResignCancelled`
- Fired by the game or the mod's Java code whenever `CMSNResignCancelled` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria
```

Variables / flags checked: `$id`

## Text shown

> "Well, maybe stop playing pranks like this next time."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AdjustRepActivePerson NEUTRAL -1
```
