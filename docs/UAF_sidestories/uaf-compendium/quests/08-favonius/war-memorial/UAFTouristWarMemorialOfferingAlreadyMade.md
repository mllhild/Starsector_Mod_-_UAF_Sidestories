# UAFTouristWarMemorialOfferingAlreadyMade

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1248 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialOfferingAlreadyMade`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialMakeOffering`.
- **Reached from:**
  - [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md) (option: "Make an offering")

## Conditions and variables checked

```
$option == UAFWarMemorialMakeOffering
$uafDonationMade score:100
```

Variables / flags checked: `$option`, `$uafDonationMade`

## Text shown

> You've made a contribution recently so providing another at this time might be viewed as an unseemly act of pride.

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
