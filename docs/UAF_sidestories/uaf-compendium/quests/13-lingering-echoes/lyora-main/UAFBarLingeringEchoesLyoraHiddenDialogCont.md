# UAFBarLingeringEchoesLyoraHiddenDialogCont

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1632 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesLyoraHiddenDialogCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoes_LyoraHiddenDialogCont`.
- **Reached from:**
  - [UAFBarLingeringEchoesLyoraHiddenDialog](UAFBarLingeringEchoesLyoraHiddenDialog.md) (option: "(Maybe I'll be able to ask her about it in the future…)")

## Conditions and variables checked

```
$option == UAFLingeringEchoes_LyoraHiddenDialogCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLingeringEchoesFireLyoraHiddenDialog = true
```

## Text shown

> Before you can get lost in your inner monologue, your executive officer reminds you that you are to escort her squadron to the mission area. Keep her safe and protect her from any potential targets.

## Images shown

_No image change._

## Player options

- **"Close the comm link"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
$global.UAFLingeringEchoesFireLyoraHiddenDialog = true
```
