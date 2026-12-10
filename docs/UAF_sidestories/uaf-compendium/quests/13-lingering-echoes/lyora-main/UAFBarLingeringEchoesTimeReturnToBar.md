# UAFBarLingeringEchoesTimeReturnToBar

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1618 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesTimeReturnToBar`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_GoBackToBar`.
- **Reached from:**
  - [UAFBarLingeringEchoesTimeForPreperations](UAFBarLingeringEchoesTimeForPreperations.md) (option: "Return to bar")
  - [UAFBarLingeringEchoesBarLeaveVIPRoomNoLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomNoLyoraShip.md) (option: "Return to bar")
  - [UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip.md) (option: "Return to bar")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_GoBackToBar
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
EndConversation DO_NOT_FIRE
RestoreSavedVisual
BarCMD showOptions
```
