# mayuUAFServiceBaySmodOptionKCSelectRemover

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1344 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBaySmodOptionKCSelectRemover`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSconfirmSmodKC`.
- **Reached from:**
  - [mayuUAFServiceBaySmodOptionKCSelectProceed](mayuUAFServiceBaySmodOptionKCSelectProceed.md) (option: "Confirm")

## Conditions and variables checked

```
$option == uaf_OWSconfirmSmodKC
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
UAFOrbitalWorksService UAFremoveSmodsKC
```
