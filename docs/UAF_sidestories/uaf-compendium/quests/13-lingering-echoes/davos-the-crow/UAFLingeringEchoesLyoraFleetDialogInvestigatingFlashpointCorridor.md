# UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1668 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesLyoraFleetDialogInvestigatingFlashpointCorridor`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$entity.UAF_LingeringEchoesLyoraFleet  score:1000
$global.UAFLingeringEchoesLyoraHasOrbitedItFirst
!$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated
!$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated
```

Variables / flags checked: `$entity.UAF_LingeringEchoesLyoraFleet`, `$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated`, `$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated`, `$global.UAFLingeringEchoesLyoraHasOrbitedItFirst`

## Text shown

> "Greetings, captain. We're going through the wreckage trying to find out exactly what happened here. Between you and me, this place is giving my salvage crews the chills."
> OR
> "Oh, hello there, captain. If you are curious about how long our investigation will take, I'd say, two to three days. I don't expect anything else to happen 'til then."
> OR
> "Oh, it's you, captain. Thanks for checking in. We're still going through the area. Nothing conclusive yet. After this, I'm planning on dealing out some special meals. This place is starting to spook even me."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlights "two to three days"
```
