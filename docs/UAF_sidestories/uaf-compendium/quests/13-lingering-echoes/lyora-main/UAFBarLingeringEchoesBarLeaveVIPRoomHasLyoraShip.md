# UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1628 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_BarInteractionNearFinish`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarExpectationsPart2](UAFBarLingeringEchoesBarExpectationsPart2.md) (option: ""Alright."")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_BarInteractionNearFinish
UAFHasShip uaf_lyora_prototype
```

Variables / flags checked: `$option`

Condition commands: `UAFHasShip`

Variables / flags set:

```
$global.UAFLingeringEchoesMissionIntroduction = true
$global.UAFLingeringEchoesTriggerLyoraHiddenDialog = true
```

## Text shown

> You finish your drink before saying your goodbyes, leaving Lyora alone to enjoy the sunset. You also inform your executive officer to be on high alert, just in case you're hosting a saboteur within your ranks.

## Images shown

_No image change._

## Player options

- **"Return to bar"** (`UAF_LingeringEcho_GoBackToBar`)
  - Leads to: [UAFBarLingeringEchoesTimeReturnToBar](UAFBarLingeringEchoesTimeReturnToBar.md)
  - Availability: always shown

## Full script

```
$global.UAFLingeringEchoesMissionIntroduction = true
UAFLingeringEchoesCMD spawnLyoraFleet
$global.UAFLingeringEchoesTriggerLyoraHiddenDialog = true
```
