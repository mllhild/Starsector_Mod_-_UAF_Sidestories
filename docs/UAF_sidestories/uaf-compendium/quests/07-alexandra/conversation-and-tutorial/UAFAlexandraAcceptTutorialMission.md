# UAFAlexandraAcceptTutorialMission

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 920 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraAcceptTutorialMission`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AlexandraPickupTutorialMission`.
- **Reached from:**
  - [UAFAlexandraMiningAsk](UAFAlexandraMiningAsk.md) (option: ""Sure, you can leave that to me, I'll do my best."")

## Conditions and variables checked

```
$option == AlexandraPickupTutorialMission
```

Variables / flags checked: `$option`

## Text shown

> "Excellent. That's what I wanted to hear from you."

## Images shown

_No image change._

## Player options

- **"Ask for more details"** (`AlexandraPickupTutorialMissionCont`)
  - Leads to: [UAFAlexandraAcceptTutorialMissionCont](UAFAlexandraAcceptTutorialMissionCont.md)
  - Availability: always shown

## Full script

```
BeginMission UAFAlexandraTutorialDeliveryMission
```
