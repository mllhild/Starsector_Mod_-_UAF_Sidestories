# UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1670 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesLyoraFleetDialogFlashpointCorridorPostEncounterReturnAurora`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$entity.UAF_LingeringEchoesLyoraFleet  score:1000
$global.UAFLingeringEchoesLyoraHasOrbitedItFirst
$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated
$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated
```

Variables / flags checked: `$entity.UAF_LingeringEchoesLyoraFleet`, `$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated`, `$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated`, `$global.UAFLingeringEchoesLyoraHasOrbitedItFirst`

## Text shown

> Lyora's exhausted face appears on your comm-screen. "Ah, captain…" Her mouth opens and closes finding the right words...
> OR
> "I heard a lot of spacer's horror stories but nothing like this..."
> OR
> "But... those wrecks were dead... Right?"
> OR
> "How is any of this possible?"
> OR
> "Stolen ships...? But the disappearing wrecks..."
> OR
> "You saw them too, didn't you..? Ghost ships..."
> OR
> "Are they still out there...?"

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
