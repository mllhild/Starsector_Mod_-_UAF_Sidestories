# UAFSolvyHireHaveRequirementsCont

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1474 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireHaveRequirementsCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyRecruitHaveReqCont`.
- **Reached from:**
  - [UAFSolvyHireHaveRequirements](UAFSolvyHireHaveRequirements.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFSolvyRecruitHaveReqCont
```

Variables / flags checked: `$option`

## Text shown

> "I have good news, my request for temporary transfer was approved by the high command~" She pulled back, lightly blushing. She seemed to be happy about the news. "It took a lot of convincing and a bit of back and forth with the others but they agreed to let me take a long-term leave under the guise of a ‘diplomatic survey, exploration, and combat experience accumulation’." She said with air quotes.

## Images shown

_No image change._

## Player options

- **""That’s good news indeed. welcome to the fleet, Solvernia!""** (`UAFSolvyCGScene`)
  - Leads to: [UAFSolvyHireRecruitedCG](UAFSolvyHireRecruitedCG.md)
  - Availability: always shown

## Full script

```
(empty)
```
