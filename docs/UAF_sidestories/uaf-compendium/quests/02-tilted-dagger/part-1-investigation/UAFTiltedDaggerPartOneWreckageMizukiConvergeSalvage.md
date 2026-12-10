# UAFTiltedDaggerPartOneWreckageMizukiConvergeSalvage

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 134 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiConvergeSalvage`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeSalvage`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageMizukiConvergeCont](UAFTiltedDaggerPartOneWreckageMizukiConvergeCont.md) (option: "Proceed to salvage UAFS Resolution")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeSalvage
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Continue to salvage"** (`#salExplore`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
SalvageSpecialInteraction
```
