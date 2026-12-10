# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 437 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFBarTiltedDaggerPartThree_ReportBackToNurCont1`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusion](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusion.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFBarTiltedDaggerPartThree_ReportBackToNurCont1
```

Variables / flags checked: `$option`

## Text shown

> "As for the Hyper Aria prototypes, we can't exactly put spilled milk back into a broken glass. So as part of the compensation package, you will be allowed to retain the prototypes you secured, though its maintenance will also be solely your responsibility." Said Omiko, Alexandra's liaison officer. "Just remember to send us back the flight data and be discreet about its specifications. This concludes our business, captain."

## Images shown

- Illustration `hyperaria_hangar` → `graphics/illustrations/hyper_aria_hangar.png`

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartThree_GoodConclusionFinaleOption` → [UAFTiltedDaggerPartThreeGoodConclusionFinaleOption](UAFTiltedDaggerPartThreeGoodConclusionFinaleOption.md)

## Full script

```
UAFTiltedDaggerv2 RewardHyperaria
ShowImageVisual hyperaria_hangar
FireAll UAFTiltedDaggerPartThree_GoodConclusionFinaleOption
```
