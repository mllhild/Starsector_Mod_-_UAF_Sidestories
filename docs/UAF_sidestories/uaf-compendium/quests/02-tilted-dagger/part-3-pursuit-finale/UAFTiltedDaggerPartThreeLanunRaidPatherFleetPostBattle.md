# UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 368 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartThree_LanunPostBattle`
- Fired by the game or the mod's Java code whenever `UAFTiltedDaggerPartThree_LanunPostBattle` runs and the conditions below are true.

## Conditions and variables checked

```
!$global.UAFTiltedDaggerPartThree_LanunPostDialog
```

Variables / flags checked: `$global.UAFTiltedDaggerPartThree_LanunPostDialog`

Variables / flags set:

```
$global.UAFTiltedDaggerPartThree_LanunPatherTraitorKilled = true
$global.UAFTiltedDaggerPartThree_LanunPostDialog = true
```

## Text shown

> With any would-be escapees now spaced or stranded, you turn your attention to the listening post itself. Your bridge crew informs you that Yimie and Mizuki have already descended with fireteams during the naval engagement. You prepare to catch up with them.

## Images shown

_No image change._

## Player options

- **"Proceed down the station"** (`UAFTiltedDaggerPartThree_LanunPatherFleetTraitorWonPostBattleCont`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattleEnd](UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattleEnd.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Your bridge crew informs you that Yimie and Mizuki have already descended with fireteams during the naval engagement"
$global.UAFTiltedDaggerPartThree_LanunPatherTraitorKilled = true
Call $global.UAFTiltedDaggerMissionPartThree updateStage
$global.UAFTiltedDaggerPartThree_LanunPostDialog = true
```
