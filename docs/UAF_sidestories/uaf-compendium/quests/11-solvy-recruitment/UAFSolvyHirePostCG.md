# UAFSolvyHirePostCG

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1476 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHirePostCG`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyCGSceneConclusion`.
- **Reached from:**
  - [UAFSolvyHireRecruitedCG](UAFSolvyHireRecruitedCG.md) (option: "The End.")

## Conditions and variables checked

```
$option == UAFSolvyCGSceneConclusion
```

Variables / flags checked: `$option`

## Text shown

> DEV -CY // Congratulations for making up this far! I hope you enjoyed the mod and its content as you have finally reached the end of the sandbox campaign playtest. The primary story elements are not included yet because I am not mentally ready to write for all that just yet. We’re still focused on refining the mod’s replayability and core gameplay first.
>
> Most of the stuff you probably went through such as character and ship unlocks are likely to be changed in the future depending on the circumstances. Please, do have a nice day and enjoy your Starsector adventures!

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Leave"** (`UAFSolvyRecruitmentEnd`)
  - Leads to: [UAFSolvyHireEND](UAFSolvyHireEND.md)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
#SetPersonHidden uaf_capt_solvernia true
```
