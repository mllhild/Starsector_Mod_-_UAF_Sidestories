# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 326 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationAlexandraVoiceMail`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra.md) (option: "Open the message")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationAlexandraVoiceMail
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Close the message"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationAlexandraVoiceMailEnd`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd.md)
  - Availability: always shown

## Full script

```
UAFTiltedDaggerPartThreeCMD AlexandraVoiceMail
```
