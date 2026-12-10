# UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford

_Quest line: Project Lynx upgrades and final mission · rules.csv row 635 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford`

## How it starts / trigger

- **Trigger:** `UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford`
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md) (script: "FireBest UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford")
  - [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) (script: "FireBest UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford")

## Conditions and variables checked

```
$player.volatiles >= $volatilesReqNDYLynx
$player.rare_metals >= $raremetalsReqNDYLynx
```

Variables / flags checked: `$player.rare_metals`, `$player.volatiles`, `$raremetalsReqNDYLynx`, `$volatilesReqNDYLynx`

Variables / flags set:

```
$canProvideMatsLynxNDY = true 0
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
$canProvideMatsLynxNDY = true 0
```
