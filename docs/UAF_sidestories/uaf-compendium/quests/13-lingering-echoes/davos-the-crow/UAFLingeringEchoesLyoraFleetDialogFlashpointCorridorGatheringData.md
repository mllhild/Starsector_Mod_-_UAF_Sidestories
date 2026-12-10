# UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1669 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorGatheringData`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$entity.UAF_LingeringEchoesLyoraFleet  score:1000
$global.UAFLingeringEchoesLyoraHasOrbitedItFirst
$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated
!$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated
```

Variables / flags checked: `$entity.UAF_LingeringEchoesLyoraFleet`, `$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated`, `$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated`, `$global.UAFLingeringEchoesLyoraHasOrbitedItFirst`

## Text shown

> "Captain, I'm readying weapons. I don't know who or what those are but if they're looking for a fight, I've got my guns loaded."

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
(empty)
```
