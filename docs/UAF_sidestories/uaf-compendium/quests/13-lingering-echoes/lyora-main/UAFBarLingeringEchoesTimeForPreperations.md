# UAFBarLingeringEchoesTimeForPreperations

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1617 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesTimeForPreperations`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_ComebackLater`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarAfterStart](UAFBarLingeringEchoesBarAfterStart.md) (option: ""I need more time to prepare."")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_ComebackLater
```

Variables / flags checked: `$option`

## Text shown

> "I understand, Starfarer. According to the intel available to us, the 'Beekeepers' confirmed that we might have at least 180 days before the target becomes too difficult for us to track. Don't take too long." The Vice Admiral sighs with concern, rubbing his forehead softly. 
> OR
> "Fret not, old friend. On the bright side, the delay also allows me more time to brief my men and prepare my squadron for the mission." The commodore gives Naggy a confident thumbs-up.
> OR
> "Fair enough. Feel free to come back here whenever you think you’re ready. Starfarer." You finish your drink and bid farewell to the officers.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Return to bar"** (`UAF_LingeringEcho_GoBackToBar`)
  - Leads to: [UAFBarLingeringEchoesTimeReturnToBar](UAFBarLingeringEchoesTimeReturnToBar.md)
  - Availability: always shown

## Full script

```
UAFLingeringEchoesHandleBeforeLeavingBarPrep
#UAF_LingeringEcho_ComebackLater
```
