# UAFBarLingeringEchoesPreEncounterDialogCont1

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1637 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesPreEncounterDialogCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoes_PreBattleDialogContinue1`.
- **Reached from:**
  - [UAFBarLingeringEchoesPreEncounterDialogCont](UAFBarLingeringEchoesPreEncounterDialogCont.md) (option: ""What's wrong!?"")

## Conditions and variables checked

```
$option == UAFLingeringEchoes_PreBattleDialogContinue1
```

Variables / flags checked: `$option`

## Text shown

> "That ship, I recognize it... It's the UAFS Mamiya. But, we've seen her wreck. I have eyes on it right now. This other one is fully intact. Brand new, in fact. It's just adrift for now, but it's maintaining power..." Someone yells from the background. Lyora is about to respond when another voice calls out. And another. You make out the words 'new contact' in the din.

## Images shown

_No image change._

## Player options

- **""What's going on?""** (`UAFLingeringEchoes_PreBattleDialogContinue2`)
  - Leads to: [UAFBarLingeringEchoesPreEncounterDialogCont2](UAFBarLingeringEchoesPreEncounterDialogCont2.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "UAFS Mamiya"
```
