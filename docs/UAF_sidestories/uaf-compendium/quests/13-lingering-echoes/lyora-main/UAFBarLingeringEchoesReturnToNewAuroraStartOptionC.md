# UAFBarLingeringEchoesReturnToNewAuroraStartOptionC

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1654 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraStartOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptC`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptions](UAFBarLingeringEchoesReturnToNewAuroraStartOptions.md) (option: ""Hello, beautiful!"")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptC
```

Variables / flags checked: `$option`

## Text shown

> The two in white glare at you with contempt, voiding what warmth they had for you. You glance over at Naggy and Lyora. They are both utterly dumbfounded, mouths agape, by your rather bold but foolish endeavour to flirt during a critical moment such as this. Suffice to say, you have made a poor choice of words.

## Images shown

_No image change._

## Player options

- **""...""** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConverge`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge](UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_rear_admiral_davos_tamor HOSTILE -30
AdjustRepPerson uaf_admiral_alyssa_pyre HOSTILE -30
```
