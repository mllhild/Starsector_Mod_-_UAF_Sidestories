# UAFAlexandraProcurementMissionproComDeliverGreeting

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 971 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraProcurementMissionproComDeliverGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$proCom_needsCommodity score:1000
Call $proCom_ref updateData
$proCom_playerHasEnough
```

Variables / flags checked: `$proCom_needsCommodity`, `$proCom_playerHasEnough`, `$proCom_ref`

Condition commands: `Call`

## Text shown

> "Ah, you must be $playerName. We've been expecting you." $personName reads a datapad, "And I believe- yes, it says here you're delivering $proCom_quantity units of $proCom_commodityName. Is that correct?"

## Images shown

- Portrait of `(active person)`

## Player options

- **"Deliver the $proCom_commodityName"** (`proCom_deliver`)
  - Leads to: [UAFAlexandraProcurementMissionproComDeliverOptionSel](UAFAlexandraProcurementMissionproComDeliverOptionSel.md)
  - Availability: always shown
- **"Cut the comm link"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
ShowPersonVisual
SetTextHighlights $proCom_quantity $proCom_pricePerUnit
```
