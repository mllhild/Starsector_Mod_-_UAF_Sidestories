# UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 213 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodC`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) (option: "Contact Alexandra")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartTwoMethodCMetAlexandra = true
```

## Text shown

> You tell Mizuki you’d like to try something first. Leaving Mizuki to plot out plan B, you head over to meet with Alexandra. She is already waiting for you when you arrive. "You’d better have a damn good reason as to why you want me to release a war criminal into your custody."

## Images shown

- Conversation with (portrait) `uaf_alexandra`

## Player options

- **"You explain to her that you’re confident in her innocence"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionA`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded.md) when `!UAFRelationCheck ">" 9`
    - costs 1 story point(s) (set by [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra.md))
    - tooltip: "This option requires 10 or more relation with Alexandra Yamato."
- **"You explain to her that you have leads on another suspect"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionB`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionB](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionB.md)
  - Availability: always shown

Also runs: `FireBest UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA_AlexandraDisableIfNeeded` → [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded.md)

## Full script

```
BeginConversation uaf_alexandra true true
FireBest UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA_AlexandraDisableIfNeeded
$player.UAFTiltedDaggerPartTwoMethodCMetAlexandra = true
SetStoryOption UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionA 1  UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptionA general "Use your connection with Alexandra."
```
