# UAFAlexandraDeclineTutorialMissionCheckHasLoanedFreighter

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 929 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMissionCheckHasLoanedFreighter`

## How it starts / trigger

- **Trigger:** `UAFAlexandraTutorialDeliveryMissionHasTsubame`
- **Reached from:**
  - [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md) (script: "FireBest UAFAlexandraTutorialDeliveryMissionHasTsubame")

## Conditions and variables checked

```
!PlayerFleetHasShipWithId UAF_Alexandra_MiyoJuliet
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetEnabled AlexandraPickupTutorialDelivered false
SetTooltip AlexandraPickupTutorialDelivered "To complete the delivery mission, you must have the UAFS Tsubame in your fleet."
SetTooltipHighlights AlexandraPickupTutorialDelivered "UAFS Tsubame"
```
