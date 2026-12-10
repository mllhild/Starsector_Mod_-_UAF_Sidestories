# UAFSolvyHireGate

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1455 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireGate`

## How it starts / trigger

- **Trigger:** `PopulateSolvyChatOptions`
- **Reached from:**
  - [UAFSolvyChatInitiator](UAFSolvyChatInitiator.md) (script: "FireAll PopulateSolvyChatOptions")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$player.UAFNiaSentRegards
$player.UAFNiaSentRegardsReport
UAFRelationCheck ">" 99
!$global.UAFSolverniaCaptRecruited
```

Variables / flags checked: `$global.UAFSolverniaCaptRecruited`, `$id`, `$player.UAFNiaSentRegards`, `$player.UAFNiaSentRegardsReport`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask Solvernia to join your fleet"** (`UAFSolvyHireIntroduction`)
  - Leads to: [UAFSolvyHireIntroduction](UAFSolvyHireIntroduction.md)
  - Availability:
    - set disabled by [UAFSolvyHireCheckFactionRelation](UAFSolvyHireCheckFactionRelation.md) when `!UAFFactionRelCheck uaf 100 100`
    - set disabled by [UAFSolvyHireCheckSolvShipReward](UAFSolvyHireCheckSolvShipReward.md) when `!$global.SolverniaShipGET`
    - tooltip: "You must be at maximum level of relationship with the Federation."
    - tooltip: "You must acquire the Solvernia-class Super Capital from Queen Aeria."

Also runs: `FireBest CheckSolvyHireableGate` → [UAFSolvyHireCheckFactionRelation](UAFSolvyHireCheckFactionRelation.md), [UAFSolvyHireCheckSolvShipReward](UAFSolvyHireCheckSolvShipReward.md)

## Full script

```
FireBest CheckSolvyHireableGate
```
