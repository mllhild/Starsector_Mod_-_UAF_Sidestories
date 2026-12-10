# UAFTouristWarMemorialCancelOffering

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1253 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialCancelOffering`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialCancelOffering`.
- **Reached from:**
  - [UAFTouristWarMemorialOfferingEnough](UAFTouristWarMemorialOfferingEnough.md) (option: "Never mind")

## Conditions and variables checked

```
$option == UAFWarMemorialCancelOffering
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFTouristWarMemorialMainOptions` → [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md)

## Full script

```
FireBest UAFTouristWarMemorialMainOptions
```
