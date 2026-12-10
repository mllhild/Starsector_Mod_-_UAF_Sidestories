# UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 381 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionFailure`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionFailure
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartThree_ReturnToNur = true
$global.UAFTiltedDaggerPartThree_LanunPostOperation = true
```

## Text shown

> After dealing with Mizuki's body, you write your initial report of the situation to the UAF. With plans to send it back once you reach the ideal comms relay, you make your way back to Nur.

## Images shown

_No image change._

## Player options

- **"Leave Lanun and return to Nur"** (`UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionFailureEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailureEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailureEnd.md)
  - Availability: always shown

## Full script

```
AdjustRep uaf HOSTILE -5
$global.UAFTiltedDaggerPartThree_ReturnToNur = true
Call $global.UAFTiltedDaggerMissionPartThree updateStage
$global.UAFTiltedDaggerPartThree_LanunPostOperation = true
```
