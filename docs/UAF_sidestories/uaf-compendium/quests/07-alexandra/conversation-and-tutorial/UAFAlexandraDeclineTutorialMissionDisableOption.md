# UAFAlexandraDeclineTutorialMissionDisableOption

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 931 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMissionDisableOption`

## How it starts / trigger

- **Trigger:** `UAFAlexandraTutorialDeliveryMissionDisableOptionIfNeeded`
- **Reached from:**
  - [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md) (script: "FireBest UAFAlexandraTutorialDeliveryMissionDisableOptionIfNeeded")

## Conditions and variables checked

```
!$canProvideMaterialsForAlexandraTutorialDelivery
```

Variables / flags checked: `$canProvideMaterialsForAlexandraTutorialDelivery`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip AlexandraPickupTutorialDelivered "You lack the materials for this delivery."
SetEnabled AlexandraPickupTutorialDelivered false
```
