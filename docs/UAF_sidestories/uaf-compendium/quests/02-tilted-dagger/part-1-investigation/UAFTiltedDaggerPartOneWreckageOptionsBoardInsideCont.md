# UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 115 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageOptionBoardingCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardInside](UAFTiltedDaggerPartOneWreckageOptionsBoardInside.md) (option: "Open it")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageOptionBoardingCont
```

Variables / flags checked: `$option`

## Text shown

> Your security team rallies behind you as your salvagers get to work cutting the lock. As soon as the door comes off, several gunshots ring out, ricocheting about the room. Through the ringing of your ears, you hear a voice.
>
> "Nobody move!" a panicked woman yells out. "Anyone comes any closer and I’ll space everyone here!" You can make out the faint noise of a pin being pulled. She hasn’t let go of the fuse yet, but your crew is confident they can seal the compartment before the grenade can blow.

## Images shown

- Conversation with (portrait) `uaf_mizuki`

## Player options

- **""Commander Thompson sent us.""** (`UAFTiltedDaggerPartOne_WreckageMizukiOptionA`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiOptionA](UAFTiltedDaggerPartOneWreckageMizukiOptionA.md)
  - Availability: always shown
- **""Just drop the grenade and we'll talk.""** (`UAFTiltedDaggerPartOne_WreckageMizukiOptionB`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiOptionB](UAFTiltedDaggerPartOneWreckageMizukiOptionB.md)
  - Availability: always shown
- **"Rush in and take her by surprise"** (`UAFTiltedDaggerPartOne_WreckageMizukiOptionC`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiOptionC](UAFTiltedDaggerPartOneWreckageMizukiOptionC.md)
  - Availability:
    - costs 2 story point(s) (set by [UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont](UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont.md))

## Full script

```
BeginConversation uaf_mizuki true true
#FireBest UAFTiltedDaggerPartOne_WreckageMizukiOptionCDisableSP
SetStoryOption UAFTiltedDaggerPartOne_WreckageMizukiOptionC 2  UAFTiltedDaggerPartOne_WreckageMizukiOptionC general "Move swiftly."
#SetOptionColor UAFTiltedDaggerPartOne_WreckageMizukiOptionC "159,233,125,255"
```
