# UAFTouristWarMemorialGiveOfferingFirstTime

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1252 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialGiveOfferingFirstTime`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialGiveOffering`.
- **Reached from:**
  - [UAFTouristWarMemorialOfferingEnough](UAFTouristWarMemorialOfferingEnough.md) (option: "Give 10 supplies")

## Conditions and variables checked

```
$option == UAFWarMemorialGiveOffering
!$global.UAFWarMemorialHasDonated
```

Variables / flags checked: `$global.UAFWarMemorialHasDonated`, `$option`

Variables / flags set:

```
$uafDonationMade = true 60
$global.UAFWarMemorialHasDonated = true
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFTouristWarMemorialMainOptions` → [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md)

## Full script

```
UAFTouristWarMemorialCMD makeOfferings
AddRemoveCommodity supplies -10 true
AdjustRep uaf 1
$uafDonationMade = true 60
UAFTouristWarMemorialCMD nameEngraving
$global.UAFWarMemorialHasDonated = true
FireBest UAFTouristWarMemorialMainOptions
```
