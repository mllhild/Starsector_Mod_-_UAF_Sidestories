# mayuDmodService_disableOptionNoOrangeKeycard

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1355 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuDmodService_disableOptionNoOrangeKeycard`

## How it starts / trigger

- **Trigger:** `UAFDisableIfPlayerHasNoOrangeKeycardDMOD`
- **Reached from:**
  - [mayuUAFServiceBayDmodOptionSelector](mayuUAFServiceBayDmodOptionSelector.md) (script: "FireBest UAFDisableIfPlayerHasNoOrangeKeycardDMOD")

## Conditions and variables checked

```
UAFOrbitalWorksService playerHasOrangeKeycard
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
SetTooltip uaf_OWSpaymentMethodDmodKC "You need at least one Limited Access Key Card (Orange) for this service."
SetTooltipHighlightColors uaf_OWSpaymentMethodDmodKC "255,75,15,255" "255,75,15,255" "255,75,15,255" "255,75,15,255" "255,75,15,255"
SetTooltipHighlights uaf_OWSpaymentMethodDmodKC Limited Access Key Card (Orange)
SetEnabled uaf_OWSpaymentMethodDmodKC false
```
