# UAFTouristWarMemorialOpenDialog

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1227 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialOpenDialog`

## How it starts / trigger

- **Trigger:** `OpenInteractionDialog`
- Fired by the game or the mod's Java code whenever `OpenInteractionDialog` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_favonius_tourist_war_memorial score:1000
$tag:uaf_favonius_war_memorial
```

Variables / flags checked: `$id`, `$tag`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

Also runs: `FireAll UAFTouristWarMemorialMainOptions` → [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md)

## Full script

```
PrintDescription 1
ShowDefaultVisual
FireAll UAFTouristWarMemorialMainOptions
```
