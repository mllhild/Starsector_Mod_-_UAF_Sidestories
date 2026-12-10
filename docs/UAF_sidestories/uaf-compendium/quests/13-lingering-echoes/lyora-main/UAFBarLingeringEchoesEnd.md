# UAFBarLingeringEchoesEnd

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1664 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEchoesMissionEnd`.
- **Reached from:**
  - [UAFBarLingeringEchoesEpilogueCont](UAFBarLingeringEchoesEpilogueCont.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAF_LingeringEchoesMissionEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `RestoreSavedVisual`

## Player options

_No options of its own._

## Full script

```
#EndConversation DO_NOT_FIRE
RestoreSavedVisual
#BarCMD showOptions
DismissDialog
```
