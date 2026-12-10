# mayuUAFServiceBayDmodOptionCCSelectRemover

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1366 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayDmodOptionCCSelectRemover`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSconfirmDmodCC`.
- **Reached from:**
  - [mayuUAFServiceBayDmodOptionCCSelectProceed](mayuUAFServiceBayDmodOptionCCSelectProceed.md) (option: "Confirm")

## Conditions and variables checked

```
$option == uaf_OWSconfirmDmodCC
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
UAFOrbitalWorksService UAFremoveDmodsCC
```
