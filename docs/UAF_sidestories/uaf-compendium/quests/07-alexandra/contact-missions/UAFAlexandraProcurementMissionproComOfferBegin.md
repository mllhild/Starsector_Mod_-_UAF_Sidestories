# UAFAlexandraProcurementMissionproComOfferBegin

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 967 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraProcurementMissionproComOfferBegin`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_proCom_start`.
- **Reached from:**
  - [UAFAlexandraProcurementMissionproComOfferOption](UAFAlexandraProcurementMissionproComOfferOption.md) (option: "Ask about the $proCom_commodityName procurement (Special)")

## Conditions and variables checked

```
$option == uaf_proCom_start
```

Variables / flags checked: `$option`

Variables / flags set:

```
$missionId = UAFAlexandraProcurementMission
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Accept"** (`contact_accept`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown
- **"Decline"** (`contact_decline`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

Also runs: `FireBest UAFProComOfferText` → [UAFAlexandraProcurementMissionproComTextLocal](UAFAlexandraProcurementMissionproComTextLocal.md), [UAFAlexandraProcurementMissionproComTextRemote](UAFAlexandraProcurementMissionproComTextRemote.md)

## Full script

```
$missionId = UAFAlexandraProcurementMission
FireBest UAFProComOfferText
```
