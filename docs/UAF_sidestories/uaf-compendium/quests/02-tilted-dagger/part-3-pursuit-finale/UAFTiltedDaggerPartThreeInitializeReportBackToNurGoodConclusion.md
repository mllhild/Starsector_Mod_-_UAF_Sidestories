# UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusion

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 436 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusion`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFBarTiltedDaggerPartThree_ReportBackToNurCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurInitializeOption](UAFTiltedDaggerPartThreeInitializeReportBackToNurInitializeOption.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFBarTiltedDaggerPartThree_ReportBackToNurCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerMissionPartThree_Completed = true
```

## Text shown

> During what the top brass is calling the Resolution Incident, you helped clear Yimie Thompson's name with Mizuki. Both officers are now undergoing reassignment.
>
> As for rewarding your part in this matter, UAF High Command struggled with considering how to address your choice not to turn in a person-of-interest during an ongoing investigation, as well as for obtaining confidential military secrets. A generous sum of hush money in the form of "material reimbursement" is transferred to you in exchange for your silence.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFBarTiltedDaggerPartThree_ReportBackToNurCont1`)
  - Leads to: [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionCont](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionCont.md)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerMissionPartThree_Completed = true
Call $global.UAFTiltedDaggerMissionPartThree updateStage
```
