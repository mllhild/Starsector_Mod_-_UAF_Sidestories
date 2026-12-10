# UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 223 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptB`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin.md) (option: "Decline Alexandra's request")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCOptB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderInvoluntary = true
```

## Text shown

> "I see... That will be all then, starfarer. Do see yourself out."
>
> After only a few minutes since leaving Alexandra's company, you hear a chime from your chief of security. "Captain, Auroran troops have stormed and seized the Resolution!" What crew you had aboard the Resolution have been swiftly detained and evicted from the ship. Those who resisted are bruised but otherwise fit for service. Alexandra's request was giving you face.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodCFinished`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished.md), [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseFinished.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_alexandra HOSTILE -1
RemoveShipWithId UAF_Tilted_Dagger_Zepporia
SetTextHighlightColors bad
SetTextHighlights "Captain, Auroran troops have stormed and seized the Resolution!"
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderInvoluntary = true
```
