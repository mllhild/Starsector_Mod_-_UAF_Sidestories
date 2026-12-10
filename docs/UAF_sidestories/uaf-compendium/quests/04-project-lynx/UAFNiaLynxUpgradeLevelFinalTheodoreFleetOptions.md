# UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions

_Quest line: Project Lynx upgrades and final mission · rules.csv row 673 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$entity.UAF_ProjectLynxTraitorFleet  score:1000
!$global.UAFProjectLynxCohenFleetDialog
```

Variables / flags checked: `$entity.UAF_ProjectLynxTraitorFleet`, `$global.UAFProjectLynxCohenFleetDialog`

## Text shown

> "Hmm, what's this? Did someone from the Federation send you to chase me?" He raises his brow. "Oh, I do have an inkling who sent you here, it must be that icy witch, Christine Forstner."
>
> "Ah, I get it now! You must be her lapdog, running around like a faithful slave. Does it please you to be doing menial chores for her? I pity you, mutt."

## Images shown

_No image change._

## Player options

- **""You will pay for your treason.""** (`UAFLynxUpgradeLevelFinalFleetEncounterCont`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight](UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight.md)
  - Availability: always shown

## Full script

```
(empty)
```
