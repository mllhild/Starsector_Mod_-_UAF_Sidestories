# UAFAlexandraDeclineTutorialMissionTargetMarketDock

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 925 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMissionTargetMarketDock`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_lunamun_market score: 100
!$global.UAFAlexandraDeliveryComplete
$global.UAFAlexandraDeliverToMarket
```

Variables / flags checked: `$global.UAFAlexandraDeliverToMarket`, `$global.UAFAlexandraDeliveryComplete`, `$market.id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Visit the port for the delivery mission"** (`AlexandraPickupTutorialDeliveryOption`)
  - Leads to: [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md)
  - Availability:
    - tooltip: "Complete the delivery mission from Alexandra Yamato."

## Full script

```
SetOptionColor AlexandraPickupTutorialDeliveryOption highlight
SetTooltip AlexandraPickupTutorialDeliveryOption "Complete the delivery mission from Alexandra Yamato."
```
