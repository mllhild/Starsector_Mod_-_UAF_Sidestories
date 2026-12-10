# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRoute

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 238 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRoute`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimie`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont.md) (option: "Restrain Yimie")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimie
```

Variables / flags checked: `$option`

## Text shown

> Before you can ask Mizuki to tell you more. The electronic door slides open with a whoosh.

## Images shown

- `HideSecondPerson`

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimieCont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont.md)
  - Availability: always shown

## Full script

```
HideSecondPerson uaf_random_tilted_dagger_officer
AdjustRepPerson uaf_yimie HOSTILE -5
```
