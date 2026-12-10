# UAFBarLingeringEchoesReturnToNewAuroraStartOptionD

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1655 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraStartOptionD`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptD`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptions](UAFBarLingeringEchoesReturnToNewAuroraStartOptions.md) (option: "Present your report to Crow and Mantis")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptD
```

Variables / flags checked: `$option`

## Text shown

> You put down the TriPad and slide it over to the stern man first. Crow takes it and carefully examines the report, one page at a time. Mantis lowers her head, her eyes hidden by the visor of her cap. The TriPad changes hands. Aside from Mantis, everyone takes their eventual turn. They look at each other and nod before proceeding.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConverge`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge](UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_rear_admiral_davos_tamor COOPERATIVE 1
AdjustRepPerson uaf_admiral_alyssa_pyre COOPERATIVE 1
```
