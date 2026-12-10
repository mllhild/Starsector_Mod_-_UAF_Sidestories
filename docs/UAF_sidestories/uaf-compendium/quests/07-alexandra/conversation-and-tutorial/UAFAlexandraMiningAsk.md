# UAFAlexandraMiningAsk

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 897 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraMiningAsk`

## How it starts / trigger

- **Trigger:** `AlexandraTutorialIntro`
- **Reached from:**
  - [UAFDefaultAlexandraFirstGreeting](UAFDefaultAlexandraFirstGreeting.md) (script: "FireAll AlexandraTutorialIntro")

## Conditions and variables checked

```
$id == uaf_alexandra score:100
```

Variables / flags checked: `$id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Sure, you can leave that to me, I'll do my best.""** (`AlexandraPickupTutorialMission`)
  - Leads to: [UAFAlexandraAcceptTutorialMission](UAFAlexandraAcceptTutorialMission.md)
  - Availability:
    - tooltip: "Accept the mission."
- **""I don't think I can.""** (`AlexandraDeclineTutorial`)
  - Leads to: [UAFAlexandraDeclineTutorialMission](UAFAlexandraDeclineTutorialMission.md)
  - Availability: always shown

## Full script

```
SetOptionColor AlexandraPickupTutorialMission highlight
SetTooltip AlexandraPickupTutorialMission "Accept the mission."
```
