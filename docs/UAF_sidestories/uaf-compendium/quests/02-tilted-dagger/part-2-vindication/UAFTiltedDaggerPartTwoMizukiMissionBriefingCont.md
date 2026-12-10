# UAFTiltedDaggerPartTwoMizukiMissionBriefingCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 195 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionBriefingCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionStartBriefingCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefing](UAFTiltedDaggerPartTwoMizukiMissionBriefing.md) (option: "Continue listening")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionStartBriefingCont
```

Variables / flags checked: `$option`

## Text shown

> "Firstly, a full-frontal assault. I’d estimate we’d need somewhere around several companies worth of marines. At least one-hundred and fifty poor souls. Though light on numbers, many of the guards on Nur are professionals and they will be on the defensive. You're guaranteed to receive a high casualty rate. We'd also be making some big headaches for some big people so expect some political backlash.  Lady Alexandra will most likely make a move in reprisal."
>
> "Or we can send in a highly trained team of infiltrators. Security is tight, so only pick your best of the best."
>
> "Once you decide, I have some items to follow up on. Do try to not fuck it up."

## Images shown

_No image change._

## Player options

- **"Full-frontal assault"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodA`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodA](UAFTiltedDaggerPartTwoMizukiMissionMethodA.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded.md) when `$player.transponderOn; #HostileFleetNearbyAndAware`
    - tooltip: "This operation requires your fleet's transponder off."
- **"Infiltration"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodB`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltration](UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltration.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidSkillCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidSkillCheckDisableIfNeeded.md) when `!UAFPlayerHasSkill tactical_drills`
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidMarineCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidMarineCheckDisableIfNeeded.md) when `!UAFMarineVeterancyCheck`
    - tooltip: "This operation requires the Tactical Drills skill and a minimum of 50 elite marines. You have $marinePlayerCount marines that are currently $marineRank rank."
    - tooltip: "This operation requires the Tactical Drills skill and a minimum of 50 elite marines. You have $marinePlayerCount marines that are currently $marineRank rank."
- **"Contact Alexandra"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodC`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveDisableIfNeeded.md) when `!UAFPlayerHasActiveContact uaf_alexandra`
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveResolutionDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveResolutionDisableIfNeeded.md) when `!PlayerFleetHasShipWithId UAF_Tilted_Dagger_Zepporia`
    - tooltip: "This method requires an active contact with Alexandra Yamato."
    - tooltip: "This method requires the UAFS Resolution in your fleet."
- **"Order Yimie's transfer to your custody"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodD`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsense](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsense.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseDisableIfNeeded.md) when `!UAFIsModCurrentlyPresent nexerelin`
    - set disabled by [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseIfOwnDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseIfOwnDisableIfNeeded.md) when `!UAFGovernorshipCheck`
    - costs 1 story point(s) (set by [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md))
    - tooltip: "This method requires Nexerelin mod."
    - tooltip: "This method requires the governorship of Nur."
- **""I still need more time to prepare.""** (`UAFTiltedDaggerPartTwo_MizukiNurMissionChangeMind`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime](UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime.md)
  - Availability: always shown

Also runs: `FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodA_RaidStartTransponderCheckDisableIfNeeded` → [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded.md), `FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodB_RaidSkillCheckDisableIfNeeded` → [UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidSkillCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidSkillCheckDisableIfNeeded.md), `FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodB_RaidMarineCheckDisableIfNeeded` → [UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidMarineCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidMarineCheckDisableIfNeeded.md), `FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodC_AlexandraContactCheckDisableIfNeeded` → [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveDisableIfNeeded.md), [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveResolutionDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveResolutionDisableIfNeeded.md), `FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodD_NexerelinGovernorshipCheckDisableIfNeeded` → [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseDisableIfNeeded.md), [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseIfOwnDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseIfOwnDisableIfNeeded.md)

## Full script

```
SetTextHighlights "Lady Alexandra will most likely make a move in reprisal"
FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodA_RaidStartTransponderCheckDisableIfNeeded

FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodB_RaidSkillCheckDisableIfNeeded
FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodB_RaidMarineCheckDisableIfNeeded

FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodC_AlexandraContactCheckDisableIfNeeded

SetStoryOption UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodD 1  UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodD general "Exert your authority to retrieve Yimie Thompson."
FireBest UAFTiltedDaggerPartTwoMizukiMissionMethodD_NexerelinGovernorshipCheckDisableIfNeeded
```
