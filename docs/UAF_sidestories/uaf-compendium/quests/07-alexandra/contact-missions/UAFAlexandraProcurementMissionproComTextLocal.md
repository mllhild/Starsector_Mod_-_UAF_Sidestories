# UAFAlexandraProcurementMissionproComTextLocal

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 968 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraProcurementMissionproComTextLocal`

## How it starts / trigger

- **Trigger:** `UAFProComOfferText`
- **Reached from:**
  - [UAFAlexandraProcurementMissionproComOfferBegin](UAFAlexandraProcurementMissionproComOfferBegin.md) (script: "FireBest UAFProComOfferText")

## Conditions and variables checked

```
$proCom_variation == LOCAL
!$proCom_barEvent
```

Variables / flags checked: `$proCom_barEvent`, `$proCom_variation`

## Text shown

> "I require $proCom_quantity units of $proCom_commodityName delivered here as soon as possible. It's a rush job so I'll pay over market value, $proCom_pricePerUnit per unit."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTextHighlights $proCom_quantity $proCom_pricePerUnit
```
