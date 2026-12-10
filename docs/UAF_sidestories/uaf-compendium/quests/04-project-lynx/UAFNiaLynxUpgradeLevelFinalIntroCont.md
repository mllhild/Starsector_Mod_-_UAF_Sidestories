# UAFNiaLynxUpgradeLevelFinalIntroCont

_Quest line: Project Lynx upgrades and final mission · rules.csv row 662 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalIntroCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageFinalIntroCont`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalIntro](UAFNiaLynxUpgradeLevelFinalIntro.md) (option: ""Any leads about the identity of the thief?"")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageFinalIntroCont
```

Variables / flags checked: `$option`

## Text shown

> "Yes, in fact, I know who it is," she says decisively, sharply, almost mechanically so. "His name is Theodore Cohen, a former weapons systems researcher of the Federation." She taps her console, sending Cohen's dossier to your TriPad.
>
> "A cunning man with an obsessive personality. We often clashed during our days back at Nova Drive Yards. It all came to a head when I denied funding for his research that had questionable ethics. Things between us were never the same after that. I hoped my transfer would ease the enmity between us. That does not seem to be the case."

## Images shown

_No image change._

## Player options

- **"Continue listening"** (`UAFNiaLynxUpgradeStageFinalIntroCont1`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalIntroCont1](UAFNiaLynxUpgradeLevelFinalIntroCont1.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Theodore Cohen"
```
