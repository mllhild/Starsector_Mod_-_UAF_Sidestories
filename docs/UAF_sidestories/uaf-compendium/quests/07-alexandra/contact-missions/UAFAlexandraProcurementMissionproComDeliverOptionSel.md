# UAFAlexandraProcurementMissionproComDeliverOptionSel

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 972 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraProcurementMissionproComDeliverOptionSel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `proCom_deliver`.
- **Reached from:**
  - [UAFAlexandraProcurementMissionproComDeliverGreeting](UAFAlexandraProcurementMissionproComDeliverGreeting.md) (option: "Deliver the $proCom_commodityName")

## Conditions and variables checked

```
$option == proCom_deliver
```

Variables / flags checked: `$option`

Variables / flags set:

```
$uaf_proCom_completed = true
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFProComCompletedText` → [UAFAlexandraProcurementMissionproComDeliverCompleted](UAFAlexandraProcurementMissionproComDeliverCompleted.md), `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireBest UAFProComCompletedText
AddCommodity credits $proCom_totalPrice
RemoveCommodity $proCom_commodityId $proCom_quantity
$uaf_proCom_completed = true
Call $proCom_ref updateStage
FireAll PopulateOptions
```
