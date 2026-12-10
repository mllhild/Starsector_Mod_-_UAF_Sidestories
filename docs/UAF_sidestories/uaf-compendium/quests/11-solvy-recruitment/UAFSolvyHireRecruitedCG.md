# UAFSolvyHireRecruitedCG

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1475 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireRecruitedCG`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyCGScene`.
- **Reached from:**
  - [UAFSolvyHireHaveRequirementsCont](UAFSolvyHireHaveRequirementsCont.md) (option: ""That’s good news indeed. welcome to the fleet, Solvernia!"")

## Conditions and variables checked

```
$option == UAFSolvyCGScene
```

Variables / flags checked: `$option`

## Text shown

> Solvernia giggled with joy. She grabbed your hand and dragged you gently over to the observation deck. You can see the faint glow of dawn approaching. "You know... Just between you and me, you can call me Solvii. So long as you’re within reach of me and my ship, you will be safe. Now, let’s watch the lovely New Auroran sky together, shall we?" She said, her head tilted slightly, standing proudly next to you as the Auroran star began to peek over the horizon, shedding warm sunlight upon you and her.

Extra text added by script:

```
AddTextSmall "Solvernia Aurora has joined your crew." good
AddTextSmall "Solvernia's Fire Support Command is now available." good
```

## Images shown

- Illustration `solvernia_cg` → `graphics/illustrations/solvernia_recruitment.png`

## Player options

- **"The End."** (`UAFSolvyCGSceneConclusion`)
  - Leads to: [UAFSolvyHirePostCG](UAFSolvyHirePostCG.md)
  - Availability: always shown

## Full script

```
ShowImageVisual solvernia_cg
AddTextSmall "Solvernia Aurora has joined your crew." good
AddTextSmall "Solvernia's Fire Support Command is now available." good
UAFSolverniaFireSupportUnlock
```
