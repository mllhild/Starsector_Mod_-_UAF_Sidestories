# UAFBarLingeringEchoesPreEncounterDialogCont

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1636 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesPreEncounterDialogCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoes_PreBattleDialogContinue`.
- **Reached from:**
  - [UAFBarLingeringEchoesPreEncounterDialog](UAFBarLingeringEchoesPreEncounterDialog.md) (option: "Accept the comm link request")

## Conditions and variables checked

```
$option == UAFLingeringEchoes_PreBattleDialogContinue
```

Variables / flags checked: `$option`

## Text shown

> After accepting the request, Commodore Lyora appears on your comm screen, clearly unsettled. "Captain, here's the initial findings we've gathered from the wreckage. The recovered samples of the shipwrecks have strange properties, according to our salvage team. They couldn't definitively articulate what made the samples so special, but my science guys are scratching their heads so hard, they're goin' bald."
>
> She pauses for a bit before continuing. "Scanners have detected unknown materials present on the wrecks. My researchers are doing their best but they need more specialised equipment therefore-" She is interrupted by someone's voice calling from out of frame. "Confirm!" The earlier voice responds back. "Sensors just picked up something in the debris field. Looks like a ship... That can't be right..."

## Images shown

- Portrait of `uaf_commodore_lyora`

## Player options

- **""What's wrong!?""** (`UAFLingeringEchoes_PreBattleDialogContinue1`)
  - Leads to: [UAFBarLingeringEchoesPreEncounterDialogCont1](UAFBarLingeringEchoesPreEncounterDialogCont1.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_commodore_lyora
SetTextHighlights "Sensors just picked up something in the debris field"
```
