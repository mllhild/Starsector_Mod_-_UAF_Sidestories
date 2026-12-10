# UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight

_Quest line: Project Lynx upgrades and final mission · rules.csv row 675 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelFinalFleetEncounterCont`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions](UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions.md) (option: ""You will pay for your treason."")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelFinalFleetEncounterCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFProjectLynxCohenFleetDialog = true
$entity.ignorePlayerCommRequests =  true
```

## Text shown

> The man sneers at your response. "Do your worst! Those fools from the Federation are too shortsighted to make the right decisions. I know you have the Lynx, I bet you are taking advantage of its variable weapon systems. You can thank me for that."
>
> "Well, it doesn't matter. I can create a better strikecraft. My ambitions are far too noble to be contained within the confines of the Federation. There are others out there who are willing to match my steps, willing to join me in achieving greatness. Once I get rid of you, I shall rise again in the core worlds!"

## Images shown

_No image change._

## Player options

- **"Engage the traitor's fleet"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlights "variable weapon systems"
$global.UAFProjectLynxCohenFleetDialog = true
$entity.ignorePlayerCommRequests =  true
```
