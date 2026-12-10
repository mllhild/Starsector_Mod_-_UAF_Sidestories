# UAFBarLingeringEchoesPreEncounterDialogCont2

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1638 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesPreEncounterDialogCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoes_PreBattleDialogContinue2`.
- **Reached from:**
  - [UAFBarLingeringEchoesPreEncounterDialogCont1](UAFBarLingeringEchoesPreEncounterDialogCont1.md) (option: ""What's going on?"")

## Conditions and variables checked

```
$option == UAFLingeringEchoes_PreBattleDialogContinue2
```

Variables / flags checked: `$option`

## Text shown

> "My comms officer just reported a surge of energy coming from the central area of the debris field. We're getting new contacts out of nowhere— " Lyora's eyes grow wide. "Something's not right. The IFF says it's the missing fleet. All escorts present and accounted for. But they're not responding to comms. What is going on?"

## Images shown

_No image change._

## Player options

- **""Maybe it's the survivors?""** (`UAFLingeringEchoes_PreBattleDialogContinue3`)
  - Leads to: [UAFBarLingeringEchoesPreEncounterDialogEnd](UAFBarLingeringEchoesPreEncounterDialogEnd.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "it's the missing fleet"
UAFLingeringEchoesCMD spawnFlashpointCorridorMimicFleet
```
