# UAFTiltedDaggerPartTwoMizukiMissionBriefing

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 193 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionBriefing`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionStartBriefing`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoOptionStart](UAFTiltedDaggerPartTwoOptionStart.md) (option: ""Yes, let's do it."")
  - [UAFTiltedDaggerPartTwoOptionStartAlt](UAFTiltedDaggerPartTwoOptionStartAlt.md) (option: ""Yes. Let's start now."")
  - [UAFTiltedDaggerPartTwoOptionStartMissionAccepted](UAFTiltedDaggerPartTwoOptionStartMissionAccepted.md) (option: ""Yes. Let's start now."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionStartBriefing
```

Variables / flags checked: `$option`

## Text shown

> "Yimie is being held in a holding facility near the spaceport. Relatively speaking, it’s rather lightly protected; most of the security is handled by private security firms. Those are easy. A single properly equipped marine can handle one, man-to-man. Our most pressing concern is the holding facility itself."
>
> Pulling up a map of the facility on her holopad, Mizuki marks the patrols and their routes, as well as shift change times." The holding facility itself is heavily fortified. We have two alternatives…"

## Images shown

_No image change._

## Player options

- **"Continue listening"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionStartBriefingCont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md)
  - Availability: always shown

## Full script

```
BeginMission UAFTiltedDaggerMissionPartTwo
```
