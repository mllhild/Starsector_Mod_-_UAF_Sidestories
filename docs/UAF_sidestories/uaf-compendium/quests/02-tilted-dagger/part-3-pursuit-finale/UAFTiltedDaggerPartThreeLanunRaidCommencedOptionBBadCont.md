# UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 385 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedOptionBCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedOptionBCont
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

- **"Leave Lanun and return to Nur"** (`UAFTiltedDaggerPartThree_LanunRaidCommencedOptionBEnd`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadEnd.md)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartThree_ReturnToNur = true
Call $global.UAFTiltedDaggerMissionPartThree updateStage
$global.UAFTiltedDaggerPartThree_LanunPostOperation = true
AdjustRep uaf HOSTILE -5
```
