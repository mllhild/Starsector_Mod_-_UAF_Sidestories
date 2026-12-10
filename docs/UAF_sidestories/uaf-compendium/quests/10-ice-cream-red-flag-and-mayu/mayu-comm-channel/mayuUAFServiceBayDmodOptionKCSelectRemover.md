# mayuUAFServiceBayDmodOptionKCSelectRemover

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1368 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayDmodOptionKCSelectRemover`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSconfirmDmodKC`.
- **Reached from:**
  - [mayuUAFServiceBayDmodOptionKCSelectProceed](mayuUAFServiceBayDmodOptionKCSelectProceed.md) (option: "Confirm")

## Conditions and variables checked

```
$option == uaf_OWSconfirmDmodKC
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
UAFOrbitalWorksService UAFremoveDmodsKC
```
