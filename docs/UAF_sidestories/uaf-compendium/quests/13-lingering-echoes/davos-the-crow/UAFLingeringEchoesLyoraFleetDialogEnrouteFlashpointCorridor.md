# UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1667 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesLyoraFleetDialogEnrouteFlashpointCorridor`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$entity.UAF_LingeringEchoesLyoraFleet  score:1000
!$global.UAFLingeringEchoesLyoraHasOrbitedItFirst
!$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated
!$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated
```

Variables / flags checked: `$entity.UAF_LingeringEchoesLyoraFleet`, `$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated`, `$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated`, `$global.UAFLingeringEchoesLyoraHasOrbitedItFirst`

## Text shown

> "Greetings, captain. Stay focused and locked-in. Don't stray too far away from my fleet. We don't know what to expect out there so keeping each other within reasonable detection is vital."
> OR
> "Hello, captain $playerName. I assume your fleet is stocked up and ready to go. In times like these, there is no such thing as too much preparation."
> OR
> "Captain. We shouldn't be too long, but just in case I packed a few extra lunches. Stay frosty and we'll do just fine."

_`OR` lines separate random variants; the game shows one of them._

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
