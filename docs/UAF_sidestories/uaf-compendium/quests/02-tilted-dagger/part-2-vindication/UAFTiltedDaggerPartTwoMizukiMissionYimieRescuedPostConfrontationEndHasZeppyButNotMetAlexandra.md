# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 325 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt.md) (option: ""I won't."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationEnd score:1000
!$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender score:1000
PlayerFleetHasShipWithId UAF_Tilted_Dagger_Zepporia
```

Variables / flags checked: `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender`, `$option`

Condition commands: `PlayerFleetHasShipWithId`

## Text shown

> You receive a chime on your TriPad. "$PlayerSirOrMadam, Aurorans have seized the Resolution!" Your chief of security says the crew you had aboard the Resolution have been swiftly detained and evicted from the ship. Those who resisted are bruised but otherwise, unharmed. Before you can ask why this was happening, Alexandra sends a message.

## Images shown

_No image change._

## Player options

- **"Open the message"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationAlexandraVoiceMail`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors bad
SetTextHighlights "$PlayerSirOrMadam, Aurorans have seized the Resolution!"
AdjustRep uaf HOSTILE -1
RemoveShipWithId UAF_Tilted_Dagger_Zepporia
```
