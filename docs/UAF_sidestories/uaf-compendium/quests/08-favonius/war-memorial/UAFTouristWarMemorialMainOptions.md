# UAFTouristWarMemorialMainOptions

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1228 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialMainOptions`

## How it starts / trigger

- **Trigger:** `UAFTouristWarMemorialMainOptions`
- **Reached from:**
  - [UAFTouristWarMemorialOpenDialog](UAFTouristWarMemorialOpenDialog.md) (script: "FireAll UAFTouristWarMemorialMainOptions")
  - [UAFTouristWarMemorialLeave1](UAFTouristWarMemorialLeave1.md) (script: "FireBest UAFTouristWarMemorialMainOptions")
  - [UAFTouristWarMemorialGiveOffering](UAFTouristWarMemorialGiveOffering.md) (script: "FireBest UAFTouristWarMemorialMainOptions")
  - [UAFTouristWarMemorialGiveOfferingFirstTime](UAFTouristWarMemorialGiveOfferingFirstTime.md) (script: "FireBest UAFTouristWarMemorialMainOptions")
  - [UAFTouristWarMemorialCancelOffering](UAFTouristWarMemorialCancelOffering.md) (script: "FireBest UAFTouristWarMemorialMainOptions")

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Visit the war memorial"** (`UAFWarMemorialInteriorVisitOptionMain`)
  - Leads to: [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md)
  - Availability: always shown
- **"Make an offering"** (`UAFWarMemorialMakeOffering`)
  - Leads to: [UAFTouristWarMemorialOfferingAlreadyMade](UAFTouristWarMemorialOfferingAlreadyMade.md), [UAFTouristWarMemorialOfferingEnough](UAFTouristWarMemorialOfferingEnough.md), [UAFTouristWarMemorialOfferingNotEnough](UAFTouristWarMemorialOfferingNotEnough.md)
  - Availability: always shown
- **"Return to your $shipOrFleet"** (`UAFWarMemorialRealLeave`)
  - Leads to: [UAFTouristWarMemorialRealLeave](UAFTouristWarMemorialRealLeave.md)
  - Availability: always shown

## Full script

```
SetShortcut UAFWarMemorialRealLeave "ESCAPE"
```
