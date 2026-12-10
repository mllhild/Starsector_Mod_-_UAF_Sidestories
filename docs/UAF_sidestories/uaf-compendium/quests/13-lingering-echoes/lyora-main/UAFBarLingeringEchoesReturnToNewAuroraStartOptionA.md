# UAFBarLingeringEchoesReturnToNewAuroraStartOptionA

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1652 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraStartOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptA`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptions](UAFBarLingeringEchoesReturnToNewAuroraStartOptions.md) (option: ""What's with the nicknames?"")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptA
```

Variables / flags checked: `$option`

## Text shown

> "Protocols. That is all you need to know for now," he said with a calm and stoic demeanor.

## Images shown

_No image change._

## Player options

- **""I see...""** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConverge`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge](UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge.md)
  - Availability: always shown

## Full script

```
(empty)
```
