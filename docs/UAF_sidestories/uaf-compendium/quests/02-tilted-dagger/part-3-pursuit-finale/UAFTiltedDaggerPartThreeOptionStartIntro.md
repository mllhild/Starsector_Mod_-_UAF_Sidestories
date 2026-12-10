# UAFTiltedDaggerPartThreeOptionStartIntro

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 337 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeOptionStartIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_SafehouseEventIntro`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeOptionStart](UAFTiltedDaggerPartThreeOptionStart.md) (option: ""Alright, let's go."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_SafehouseEventIntro
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroFirstTime = true
```

## Text shown

> "Now that everyone is on the same page, we’ve got a traitor to catch." says Mizuki.
>
> Yimie is surprised. "Already!? You’ve got a lead?"

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_FavoniusMissionStartBriefing`)
  - Leads to: [UAFTiltedDaggerPartThreeOptionStartCont](UAFTiltedDaggerPartThreeOptionStartCont.md), [UAFTiltedDaggerPartThreeOptionStartContAlt](UAFTiltedDaggerPartThreeOptionStartContAlt.md)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroFirstTime = true
```
