# UAFAlexandraProcurementMissionproComTextRemote

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 969 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraProcurementMissionproComTextRemote`

## How it starts / trigger

- **Trigger:** `UAFProComOfferText`
- **Reached from:**
  - [UAFAlexandraProcurementMissionproComOfferBegin](UAFAlexandraProcurementMissionproComOfferBegin.md) (script: "FireBest UAFProComOfferText")

## Conditions and variables checked

```
$proCom_variation == REMOTE
!$proCom_barEvent
```

Variables / flags checked: `$proCom_barEvent`, `$proCom_variation`

## Text shown

> "I need $proCom_quantity units of $proCom_commodityName delivered to $proCom_marketName - that's $proCom_dist light-years away. Due to the importance of this shipment, I'll ensure that you're paid $proCom_pricePerUnit per unit, which makes for a total of $proCom_totalPrice credits."
>
> "$proCom_PersonPost $proCom_personName will receive the shipment from you $proCom_marketOnOrAt $proCom_marketName and deliver payment upon completion."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTextHighlights $proCom_quantity $proCom_dist $proCom_pricePerUnit $proCom_totalPrice
Call $proCom_ref showMap "Destination: $proCom_marketName"
```
