# UAFBarLingeringEchoesLyoraHiddenDialog

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1631 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesLyoraHiddenDialog`

## How it starts / trigger

- **Trigger:** `UAFLingeringEchoes_LyoraHiddenDialog`
- Fired by the game or the mod's Java code whenever `UAFLingeringEchoes_LyoraHiddenDialog` runs and the conditions below are true.

## Conditions and variables checked

```
!$global.UAFLingeringEchoesFireLyoraHiddenDialog
```

Variables / flags checked: `$global.UAFLingeringEchoesFireLyoraHiddenDialog`

## Text shown

> "Greetings, Starfarer. I see you're sporting yourself a prototype destroyer. The Lyora class. Put her through her paces and let me know how she feels after this mission, eh?"  The Commodore gives you a thumbs up and a bright smile. The ship and the commodore share the same name. You wonder, could it be that it was named after her?

## Images shown

- Portrait of `uaf_commodore_lyora`

## Player options

- **"(Maybe I'll be able to ask her about it in the future…)"** (`UAFLingeringEchoes_LyoraHiddenDialogCont`)
  - Leads to: [UAFBarLingeringEchoesLyoraHiddenDialogCont](UAFBarLingeringEchoesLyoraHiddenDialogCont.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_commodore_lyora
AdjustRepPerson uaf_commodore_lyora COOPERATIVE 1
```
