# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 323 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationReturnToChase`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation.md) (option: ""I need more time to prepare."")
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt.md) (option: ""I need more time to prepare."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationReturnToChase
```

Variables / flags checked: `$option`

## Text shown

> With the tension between the two officers lightened, you let them know that you need to make further preparations. The two ultimately decide to follow your lead.
>
> "Fine. But our window will not be open forever. Settle your affairs quickly." Mizuki nods. "We'll be waiting for you back on Favonius."
>
> "Don't keep two bombshells waiting." Yimie flashes her million-credit smile.

## Images shown

_No image change._

## Player options

- **""I won't.""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationEnd`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndMetAlexandra](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndMetAlexandra.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndNoZeppy](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndNoZeppy.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Favonius"
```
