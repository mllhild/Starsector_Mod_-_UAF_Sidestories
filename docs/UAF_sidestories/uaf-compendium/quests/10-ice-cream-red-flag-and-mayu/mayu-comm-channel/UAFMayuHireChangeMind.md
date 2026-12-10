# UAFMayuHireChangeMind

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1318 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireChangeMind`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayu_changeMind`.
- **Reached from:**
  - [UAFMayuHireIntroCont3](UAFMayuHireIntroCont3.md) (option: ""Not now, I need time to think."")

## Conditions and variables checked

```
$option == UAFmayu_changeMind
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`UAFmayu_convEnd`)
  - Leads to: [UAFMayuHireConvEnd](UAFMayuHireConvEnd.md)
  - Availability: always shown

## Full script

```
#BBPlus_YandevTest
```
