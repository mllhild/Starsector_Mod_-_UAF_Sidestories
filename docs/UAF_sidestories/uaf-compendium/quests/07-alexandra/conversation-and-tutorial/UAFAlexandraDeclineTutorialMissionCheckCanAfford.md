# UAFAlexandraDeclineTutorialMissionCheckCanAfford

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 930 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMissionCheckCanAfford`

## How it starts / trigger

- **Trigger:** `UAFAlexandraTutorialDeliveryMissionHasMaterialsCheck`
- **Reached from:**
  - [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md) (script: "FireBest UAFAlexandraTutorialDeliveryMissionHasMaterialsCheck")

## Conditions and variables checked

```
$player.ore >= $oresReqAlexandraTutorialDelivery
$player.rare_ore >= $rareoresReqAlexandraTutorialDelivery
```

Variables / flags checked: `$oresReqAlexandraTutorialDelivery`, `$player.ore`, `$player.rare_ore`, `$rareoresReqAlexandraTutorialDelivery`

Variables / flags set:

```
$canProvideMaterialsForAlexandraTutorialDelivery = true 0
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
$canProvideMaterialsForAlexandraTutorialDelivery = true 0
```
