# UAFAlexandraProcurementMissionproComDeliverGreetingNotEnough

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 970 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraProcurementMissionproComDeliverGreetingNotEnough`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$proCom_needsCommodity score:1000
Call $proCom_ref updateData
!$proCom_playerHasEnough
```

Variables / flags checked: `$proCom_needsCommodity`, `$proCom_playerHasEnough`, `$proCom_ref`

Condition commands: `Call`

## Text shown

> "Yes, hello." $HeOrShe appears to be busy browsing a shipping manifest on an adjacent display, "I'm expecting a cargo of $proCom_quantity units of $proCom_commodityName. To be paid for," $hisOrHer eyes turn to you. "Upon delivery. In full."
> OR
> "I'm expecting a delivery of $proCom_commodityName, $proCom_quantity units, exact." $HeOrShe idly reads from a datapad. "That's the deal."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
SetTextHighlights $proCom_quantity
FireAll PopulateOptions
```
