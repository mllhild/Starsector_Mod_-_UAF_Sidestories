# UAFAlexandraDeclineTutorialMissionCompleteEnd

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 933 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMissionCompleteEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AlexandraPickupTutorialDeliveredExit`.
- **Reached from:**
  - [UAFAlexandraDeclineTutorialMissionComplete](UAFAlexandraDeclineTutorialMissionComplete.md) (option: "Continue")
  - [UAFAlexandraDeclineTutorialMissionLater](UAFAlexandraDeclineTutorialMissionLater.md) (option: "Return later")

## Conditions and variables checked

```
$option == AlexandraPickupTutorialDeliveredExit
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest MarketPostDock` (generic/shared menu trigger)

## Full script

```
EndConversation DO_NOT_FIRE
FireBest MarketPostDock
```
