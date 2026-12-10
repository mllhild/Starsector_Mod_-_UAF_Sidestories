# UAFAlexandraDeclineTutorialMissionLater

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 935 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMissionLater`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AlexandraPickupTutorialDeliveredCantYet`.
- **Reached from:**
  - [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md) (option: "Deliver it later")

## Conditions and variables checked

```
$option == AlexandraPickupTutorialDeliveredCantYet
```

Variables / flags checked: `$option`

## Text shown

> The port official glances over your cargo manifest and gives a small, apologetic shake of his head. "We've been instructed to receive a specific shipment from you, captain. It seems you don't have the required materials aboard at the moment."
>
> He gestures toward the bustling docks behind him. "Return when you’re ready. We'll be expecting you."

## Images shown

_No image change._

## Player options

- **"Return later"** (`AlexandraPickupTutorialDeliveredExit`)
  - Leads to: [UAFAlexandraDeclineTutorialMissionCompleteEnd](UAFAlexandraDeclineTutorialMissionCompleteEnd.md)
  - Availability: always shown

## Full script

```
(empty)
```
