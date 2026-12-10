# UAFBarLingeringEchoesBarAfterStart

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1615 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarAfterStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_Greeting_Continue`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarStartVarAOpt1A](UAFBarLingeringEchoesBarStartVarAOpt1A.md) (option: "Continue")
  - [UAFBarLingeringEchoesBarStartVarAOpt2A](UAFBarLingeringEchoesBarStartVarAOpt2A.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_Greeting_Continue
```

Variables / flags checked: `$option`

## Text shown

> "Ahem. Allow me to introduce ourselves. I am Vice Admiral Naggy of the 3rd Misthaven Fleet. This is my colleague, Commodore Lyora. One of my very best. She has her own command: the 1st Cruiser Squadron 'Lion'." You shake hands with them and exchange pleasantries, before taking your seats around the table. Your new acquaintances converse with you, giving you your general objectives. It sounds like an escort and hunt mission.
>
> "Oh, by the way, I’m afraid I can’t really share any further details from this point on due to the nature of this mission. However, if you need to think this through, or time to finish your pending tasks, we understand. Thankfully, it is not time sensitive... yet." The Vice Admiral briefly gives a dark expression, before giving you his best smile.

## Images shown

_No image change._

## Player options

- **""I'm ready.""** (`UAF_LingeringEcho_Ready`)
  - Leads to: [UAFBarLingeringEchoesReady](UAFBarLingeringEchoesReady.md)
  - Availability: always shown
- **""I need more time to prepare.""** (`UAF_LingeringEcho_ComebackLater`)
  - Leads to: [UAFBarLingeringEchoesTimeForPreperations](UAFBarLingeringEchoesTimeForPreperations.md)
  - Availability: always shown

## Full script

```
UAFLingeringEchoesCMD setConfirmationOptionMissionIntro
```
