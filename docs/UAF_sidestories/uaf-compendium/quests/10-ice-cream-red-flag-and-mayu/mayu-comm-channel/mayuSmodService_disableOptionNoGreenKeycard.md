# mayuSmodService_disableOptionNoGreenKeycard

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1331 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuSmodService_disableOptionNoGreenKeycard`

## How it starts / trigger

- **Trigger:** `UAFDisableIfPlayerHasNoGreenKeycardSMOD`
- **Reached from:**
  - [mayuUAFServiceBaySmodOptionSelector](mayuUAFServiceBaySmodOptionSelector.md) (script: "FireBest UAFDisableIfPlayerHasNoGreenKeycardSMOD")

## Conditions and variables checked

```
UAFOrbitalWorksService playerHasGreenKeycard
```

Condition commands: `UAFOrbitalWorksService`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip uaf_OWSpaymentMethodSmodKC "You need at least one Exclusive Access Key Card (Green) for this service."
SetTooltipHighlightColors uaf_OWSpaymentMethodSmodKC "5,255,5,255" "5,255,5,255" "5,255,5,255" "5,255,5,255" "5,255,5,255"
SetTooltipHighlights uaf_OWSpaymentMethodSmodKC Exclusive Access Key Card (Green)
SetEnabled uaf_OWSpaymentMethodSmodKC false
```
