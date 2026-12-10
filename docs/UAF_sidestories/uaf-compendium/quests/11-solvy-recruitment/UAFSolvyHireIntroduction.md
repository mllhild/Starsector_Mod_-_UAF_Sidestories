# UAFSolvyHireIntroduction

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1464 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireIntroduction`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyHireIntroduction`.
- **Reached from:**
  - [UAFSolvyHireGate](UAFSolvyHireGate.md) (option: "Ask Solvernia to join your fleet")

## Conditions and variables checked

```
$option == UAFSolvyHireIntroduction
!$global.UAFSolverniaCaptRecruited
```

Variables / flags checked: `$global.UAFSolverniaCaptRecruited`, `$option`

## Text shown

> Solvernia sputtered her drink, coughing as she heard the offer to join your fleet. 
>
> "You, what?!" The unexpectedly loud response caught the surrounding bridge crew off guard, who were used to seeing her being the strict and unyielding officer of the Auroran Defense Fleet. She was quick to get over her shock, wiping her lips with a pink handkerchief before looking straight at you with such furious eyes and red cheeks. "Ahem... A-Are you serious?"

## Images shown

_No image change._

## Player options

- **""Yes, I am serious about it.""** (`UAFSolvyHireIntroductionCont`)
  - Leads to: [UAFSolvyHireIntroductionCont](UAFSolvyHireIntroductionCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
