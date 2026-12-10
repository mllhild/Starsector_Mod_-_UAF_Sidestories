# mayuUAFServiceBaySmodOptionCCSelectRemover

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1342 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBaySmodOptionCCSelectRemover`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSconfirmSmodCC`.
- **Reached from:**
  - [mayuUAFServiceBaySmodOptionCCSelectProceed](mayuUAFServiceBaySmodOptionCCSelectProceed.md) (option: "Confirm")

## Conditions and variables checked

```
$option == uaf_OWSconfirmSmodCC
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
UAFOrbitalWorksService UAFremoveSmodsCC
```
