# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 327 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationAlexandraVoiceMailEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl.md) (option: "Close the message")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationAlexandraVoiceMailEnd
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderInvoluntary = true
```

## Text shown

> The message ends, and with it, so does your custody of the Resolution.

## Images shown

_No image change._

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderInvoluntary = true
```
