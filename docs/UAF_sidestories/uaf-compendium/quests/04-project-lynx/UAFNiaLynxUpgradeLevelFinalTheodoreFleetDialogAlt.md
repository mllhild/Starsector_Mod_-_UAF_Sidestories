# UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt

_Quest line: Project Lynx upgrades and final mission · rules.csv row 672 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$UAF_ProjectLynxTraitorFleet  score:10000
$global.UAFProjectLynxCohenFleetDialog score:10000
$entity.ignorePlayerCommRequests score:10000
```

Variables / flags checked: `$UAF_ProjectLynxTraitorFleet`, `$entity.ignorePlayerCommRequests`, `$global.UAFProjectLynxCohenFleetDialog`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
EndConversation NO_CONTINUE
```
