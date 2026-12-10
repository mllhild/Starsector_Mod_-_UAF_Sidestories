# UAFAlexandraProcurementMissionproComOfferOption

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 966 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraProcurementMissionproComOfferOption`

## How it starts / trigger

- **Trigger:** `UAFAlexandraProcurementMission_option`
- Fired by the game or the mod's Java code whenever `UAFAlexandraProcurementMission_option` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the $proCom_commodityName procurement (Special)"** (`uaf_proCom_start`)
  - Leads to: [UAFAlexandraProcurementMissionproComOfferBegin](UAFAlexandraProcurementMissionproComOfferBegin.md)
  - Availability: always shown

## Full script

```
SetOptionColor uaf_proCom_start highlight
```
