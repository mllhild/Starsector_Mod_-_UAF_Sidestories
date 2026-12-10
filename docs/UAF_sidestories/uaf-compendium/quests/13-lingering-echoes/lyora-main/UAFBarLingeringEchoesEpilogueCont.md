# UAFBarLingeringEchoesEpilogueCont

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1663 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesEpilogueCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeEpilogueCont`.
- **Reached from:**
  - [UAFBarLingeringEchoesEpilogue](UAFBarLingeringEchoesEpilogue.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeEpilogueCont
```

Variables / flags checked: `$option`

## Text shown

> Remembering herself, she clears her throat. "Anyway, just wanted to say thanks for pulling me out of the fire. Since talk is cheap, I left something special for you back with your crew. Take care out there. I'll be seeing you." Lyora gives you a warm handshake before letting you be on your way. "Maybe I'll break some arrows on the way back."
>
> You raise an eyebrow at the commodore's back, wondering if you heard her correctly. Probably one of those Auroran idioms.

Extra text added by script:

```
AddTextSmall "The Vengeful Crow's comm channel ID is now available in Lunamun." good
```

## Images shown

_No image change._

## Player options

- **"Leave"** (`UAF_LingeringEchoesMissionEnd`)
  - Leads to: [UAFBarLingeringEchoesEnd](UAFBarLingeringEchoesEnd.md)
  - Availability: always shown

## Full script

```
UAFAddShip uaf_lyora_prototype_standard Lionheart
UAFLingeringEchoesCMD addKeycardPoints
AddCredits 70000
UAFAddPotentialContact uaf_rear_admiral_davos_tamor
SetPersonHidden uaf_rear_admiral_davos_tamor false
AddTextSmall "The Vengeful Crow's comm channel ID is now available in Lunamun." good
UAFLingeringEchoesCMD spawnBlackSorceressFleet
```
