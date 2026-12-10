# UAFTiltedDaggerPartOneWreckageOptionsBoardInside

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 114 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOptionsBoardInside`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageOptionBoarding`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounter](UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounter.md) (option: "Search the Resolution")
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated](UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated.md) (option: "Search the Resolution")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageOptionBoarding
```

Variables / flags checked: `$option`

## Text shown

> As you and your teams thoroughly comb the ship, they report back several objects of note. First of all, several of the reported prototype aircraft are missing. Pirates would have likely stripped all of them at once, so it's likely they were used to escape the ship. The next was the locked room. This was, undoubtedly, the ship’s armory. However, there were signs that it had been opened very recently. Pirates are not known for tidiness, and would have left the hatch open after raiding it. Which can only mean that someone was inside.

## Images shown

_No image change._

## Player options

- **"Open it"** (`UAFTiltedDaggerPartOne_WreckageOptionBoardingCont`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont](UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
