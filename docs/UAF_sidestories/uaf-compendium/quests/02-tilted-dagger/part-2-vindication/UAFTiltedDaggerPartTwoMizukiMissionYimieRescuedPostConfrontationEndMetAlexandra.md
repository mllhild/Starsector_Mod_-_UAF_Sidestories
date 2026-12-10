# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndMetAlexandra

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 329 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndMetAlexandra`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt.md) (option: ""I won't."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationEnd
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender
#!PlayerFleetHasShipWithId UAF_Tilted_Dagger_Zepporia
```

Variables / flags checked: `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender`, `$option`

Condition commands: `#!PlayerFleetHasShipWithId`

## Text shown

> It doesn't take long for the crew to get settled after the confrontation is over.
>
> You have some time before your appointment on Favonius. What will your next steps be?

## Images shown

_No image change._

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlights "Favonius"
```
