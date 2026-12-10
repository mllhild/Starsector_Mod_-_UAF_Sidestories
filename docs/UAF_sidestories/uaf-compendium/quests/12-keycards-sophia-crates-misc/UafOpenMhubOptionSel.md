# UafOpenMhubOptionSel

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1596 · [back to chart](README.md)_

## Event name (rules.csv id)

`UafOpenMhubOptionSel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mh_open`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$option == mh_open score:10000
$personFaction.id == uaf score:10000
```

Variables / flags checked: `$option`, `$personFaction.id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest MHOpenText` → [UAFMimicCustomBountyBlurbMHOpenText](../13-lingering-echoes/mimic-bounty/UAFMimicCustomBountyBlurbMHOpenText.md)

## Full script

```
UAFSetHub
Call $mHub prepare
FireBest MHOpenText
Call $mHub listMissions
SetEnabled mh_open false
```
