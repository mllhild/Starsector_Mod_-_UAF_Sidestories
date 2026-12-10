# UAFSolvyHireIntroductionProveYourself

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1466 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireIntroductionProveYourself`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyHireProof`.
- **Reached from:**
  - [UAFSolvyHireIntroductionCont](UAFSolvyHireIntroductionCont.md) (option: ""Uhhh... How can I prove that to you?"")

## Conditions and variables checked

```
$option == UAFSolvyHireProof
!$global.UAFSolverniaCaptRecruited
```

Variables / flags checked: `$global.UAFSolverniaCaptRecruited`, `$option`

## Text shown

> "3000 units of freshly baked chocolate donuts! Deliver them to these coordinates personally." She demanded with a slight pout. Concerned, you asked the woman why she needed that many pastries, especially since you knew that while she loved them, you were unsure if she could devour them all in such a short amount of time.
>
> "W-well, even a woman like me must have her secrets, alright? Be a dear and get me those donuts would you?" Once again, you were left with more questions than answers. You wished you could press her and get those answers out but out of the corner of your eye you notice the nearest 808mm rail cannon angle ever so slightly towards your ship. The thought of a nuclear shell passing through the bridge quickly cut that question short. Best not to pursue the matter further.
>
> You bid your farewell to the Admiral and were left with one massive requisition order. Where and how you would obtain the donuts - is up to you.

## Images shown

_No image change._

## Player options

- **""I have returned with a shipload of donuts, ma’am.""** (`UAFSolvyRecruitHaveReq`)
  - Leads to: [UAFSolvyHireHaveRequirements](UAFSolvyHireHaveRequirements.md)
  - Availability:
    - set disabled by [UAFSolvyHireCheckSP](UAFSolvyHireCheckSP.md) when `!UAFPlayerFleet checkStoryPoint 2`
    - set disabled by [UAFSolvyHireCheckDonuts](UAFSolvyHireCheckDonuts.md) when `!PlayerHasCargo uaf_bakery_product_2 3000`
    - tooltip: "Send 3000 donuts and spend 2 story points."
    - tooltip: "You do not have enough story points."
    - tooltip: "You do not have enough donuts. Total of 3000 donuts are needed."
- **""Sorry, I don't have it right now.""** (`UAFSolvyRecruitHaveBack`)
  - Leads to: [UAFSolvyHireChangeMind](UAFSolvyHireChangeMind.md)
  - Availability: always shown

Also runs: `FireBest CheckSolvyHireable` → [UAFSolvyHireCheckSP](UAFSolvyHireCheckSP.md), [UAFSolvyHireCheckDonuts](UAFSolvyHireCheckDonuts.md)

## Full script

```
SetTextHighlights "3000 units"
FireBest CheckSolvyHireable
SetOptionColor UAFSolvyRecruitHaveReq "159,233,125,255"
SetTooltip UAFSolvyRecruitHaveReq "Send 3000 donuts and spend 2 story points."
```
