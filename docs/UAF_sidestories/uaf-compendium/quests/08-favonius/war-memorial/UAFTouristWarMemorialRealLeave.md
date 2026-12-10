# UAFTouristWarMemorialRealLeave

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1233 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialRealLeave`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialRealLeave`.
- **Reached from:**
  - [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md) (option: "Return to your $shipOrFleet")

## Conditions and variables checked

```
$option == UAFWarMemorialRealLeave
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
DismissDialog
```
