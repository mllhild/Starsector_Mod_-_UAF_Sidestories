# UAFBarLingeringEchoesBarMoreInfoAboutTarget

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1623 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarMoreInfoAboutTarget`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_MoreIntel`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarAfterReady2](UAFBarLingeringEchoesBarAfterReady2.md) (option: ""Tell me more about this target."")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_MoreIntel
```

Variables / flags checked: `$option`

## Text shown

> "I'm afraid we're unable to share any more than that. I'm sorry but this is for the sake of everyone's safety. I can't afford to risk it when there's a serious concern over internal security matters. At the very least, when this is all over. I promise that we'll have a debriefing later."  He says regrettably. It seems your inquiries must stop here for now.

## Images shown

_No image change._

## Player options

- **"Ask what to expect"** (`UAF_LingeringEcho_AskWhatToExpect`)
  - Leads to: [UAFBarLingeringEchoesBarExpectationsPart1](UAFBarLingeringEchoesBarExpectationsPart1.md)
  - Availability: always shown

## Full script

```
(empty)
```
