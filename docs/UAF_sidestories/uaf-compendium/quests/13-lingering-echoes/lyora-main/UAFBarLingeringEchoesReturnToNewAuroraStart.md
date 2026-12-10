# UAFBarLingeringEchoesReturnToNewAuroraStart

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1649 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEvent`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive.md) (bar event: "Enter the VIP Section")
  - [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive.md) (bar event: "Enter the VIP Section")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEvent
```

Variables / flags checked: `$option`

## Text shown

> Vice Admiral Naggy has been waiting to debrief you in person. However, he is not alone as there are two new faces in white uniforms sitting together alongside him. It looks as if they have been expecting you. The man studies you with eyes deeply set by exhaustion. Lyora also arrives shortly after you. Her tightly clenched fist tells you she is still unsettled by the previous battle.

## Images shown

- Conversation with (portrait) `uaf_admiral_naggy_na`
- Second portrait `uaf_admiral_alyssa_pyre`
- Third portrait `uaf_rear_admiral_davos_tamor`

## Player options

- **"Continue"** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptions`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraStartOptions](UAFBarLingeringEchoesReturnToNewAuroraStartOptions.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_admiral_naggy_na true true
ShowSecondPerson uaf_admiral_alyssa_pyre
ShowThirdPerson uaf_rear_admiral_davos_tamor
```
