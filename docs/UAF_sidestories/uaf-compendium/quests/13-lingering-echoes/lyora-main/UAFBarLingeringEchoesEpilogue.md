# UAFBarLingeringEchoesEpilogue

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1662 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesEpilogue`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeEpilogue`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont3](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont3.md) (option: "Exit the room")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeEpilogue
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLingeringEchoesMissionCompleted = true
```

## Text shown

> As you near your craft, you see someone waiting for you. The Commodore seems to have regained her bravado. "Just thought I'd see you off. Might be a while before we see each other again. Thanks for having my back out there. Couldn't have done it without ya. Ah, that reminds me. What did you think of the Lyora? I do hope the prototype fulfilled its role. Do feel free to submit your feedback to this address in Nova Drive Yards. She'll... see what she can do." You hear a chime from your personal terminal. The address at Nova Drive Yards leads to a building off the main thoroughfare. Perhaps you'll remember to pass by one day.

## Images shown

- Portrait of `uaf_commodore_lyora`

## Player options

- **""...""** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeEpilogueCont`)
  - Leads to: [UAFBarLingeringEchoesEpilogueCont](UAFBarLingeringEchoesEpilogueCont.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_commodore_lyora
AdjustRepPerson uaf_commodore_lyora COOPERATIVE 3
$global.UAFLingeringEchoesMissionCompleted = true
Call $global.UAFLingeringEchoesMission updateStage
```
