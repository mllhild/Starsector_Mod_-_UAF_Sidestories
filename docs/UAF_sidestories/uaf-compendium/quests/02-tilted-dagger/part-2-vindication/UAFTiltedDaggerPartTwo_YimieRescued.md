# UAFTiltedDaggerPartTwo_YimieRescued

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 234 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwo_YimieRescued`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwo_YimieRescued`
- Fired by the game or the mod's Java code whenever `UAFTiltedDaggerPartTwo_YimieRescued` runs and the conditions below are true.

## Conditions and variables checked

```
!$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescuedDebrief
```

Variables / flags checked: `$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescuedDebrief`

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescuedDebrief = true
```

## Text shown

> You decide to process Yimie through medical before meeting her with Mizuki, giving you a moment to breathe. As you tap your TriPad to send the message to Mizuki, you hear an electronic chime from behind you. "Already here, captain $playerName." Mizuki gives you a nod.

## Images shown

- Portrait of `uaf_mizuki`

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationYimieRescuedCont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_mizuki
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescuedDebrief = true
```
