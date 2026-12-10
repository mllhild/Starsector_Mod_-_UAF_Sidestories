# UAFBarLingeringEchoesBarReturnAfterPreperations

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1620 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarReturnAfterPreperations`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_ComeBackAfterPreparation`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarStartVarB](UAFBarLingeringEchoesBarStartVarB.md) (option: ""I have returned and readied as best as I could."")

## Conditions and variables checked

```
$option == UAF_ComeBackAfterPreparation
```

Variables / flags checked: `$option`

## Text shown

> "Welcome back, Starfarer. What convenient timing! There’s been an update regarding the mission. Please come and have a seat." Lyora welcomes you and orders you a cold drink, the same one you had the last time you came here.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAF_LingeringEcho_Continue2`)
  - Leads to: [UAFBarLingeringEchoesBarAfterReady](UAFBarLingeringEchoesBarAfterReady.md)
  - Availability: always shown

## Full script

```
(empty)
```
