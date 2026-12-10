# UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounter

_Quest line: Project Lynx upgrades and final mission · rules.csv row 670 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounter`

## How it starts / trigger

- **Trigger:** `BeginFleetEncounter`
- Fired by the game or the mod's Java code whenever `BeginFleetEncounter` runs and the conditions below are true.

## Conditions and variables checked

```
$UAF_ProjectLynxTraitorFleet  score:1000
!$global.UAFProjectLynxCohenFleetDialog
```

Variables / flags checked: `$UAF_ProjectLynxTraitorFleet`, `$global.UAFProjectLynxCohenFleetDialog`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
FleetDesc
HailPlayer
```
