# UAFSolvyHireHaveRequirements

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1473 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireHaveRequirements`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyRecruitHaveReq`.
- **Reached from:**
  - [UAFSolvyHireIntroductionProveYourself](UAFSolvyHireIntroductionProveYourself.md) (option: ""I have returned with a shipload of donuts, ma’am."")

## Conditions and variables checked

```
$option == UAFSolvyRecruitHaveReq
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFSolverniaCaptRecruited = true
```

## Text shown

> "Welcome back, $playerName. I see you have successfully returned with the donut acquisition order that I requested. Please have them transferred to local warehouse No. 4. My men will take care of them and distribute them equally amongst themselves and the local garrison. I’m sure they deserved a little break and would greatly appreciate you for this." Solvernia smiled warmly and walked up very close to you. You could feel her warm breath as she leaned forward and whispered in your ear.

## Images shown

- Sound/music: `PlayCustomSFX SFXStoryPointsSpent`

## Player options

- **"Continue"** (`UAFSolvyRecruitHaveReqCont`)
  - Leads to: [UAFSolvyHireHaveRequirementsCont](UAFSolvyHireHaveRequirementsCont.md)
  - Availability: always shown

## Full script

```
UAFHireSolvii Hire
AddRemoveCommodity uaf_bakery_product_2 -3000 true
UAFVN SpendStoryPoints 2
PlayCustomSFX SFXStoryPointsSpent
$global.UAFSolverniaCaptRecruited = true
```
