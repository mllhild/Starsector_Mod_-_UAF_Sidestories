# UAFAlexandraProcurementMissionproComBlurb

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 965 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraProcurementMissionproComBlurb`

## How it starts / trigger

- **Trigger:** `UAFAlexandraProcurementMission_blurb`
- Fired by the game or the mod's Java code whenever `UAFAlexandraProcurementMission_blurb` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_alexandra
```

Variables / flags checked: `$id`, `$isPerson`

## Text shown

> "I need to procure a quantity of $proCom_commodityName."
> OR
> "I require delivery of a cargo of $proCom_commodityName."
> OR
> "I need a shipment of $proCom_commodityName."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
