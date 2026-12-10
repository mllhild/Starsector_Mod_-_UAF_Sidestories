# UAFMimicCustomBountyOfferTextContact

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1696 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyOfferTextContact`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMimicCustomBounty_docket`.
- **Reached from:**
  - [UAFMimicCustomBountyOfferOption](UAFMimicCustomBountyOfferOption.md) (option: "Ask about the anomalous missions")

## Conditions and variables checked

```
$option == UAFMimicCustomBounty_docket
```

Variables / flags checked: `$option`

Variables / flags set:

```
$missionId = UAFMimicCustomBounty
$option = UAFMimicCustomBounty_showOptions 0
```

## Text shown

> Crow nods. The $Post pulls up a shared display with a table of intel reports.
>
> "The following information is classified, and for your eyes and ears only. Listen carefully."

Extra text added by script:

```
AddTextSmall "This mission is harder than the average bounty and should not be taken lightly." bad
```

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest DialogOptionSelected` (generic/shared menu trigger)

## Full script

```
$missionId = UAFMimicCustomBounty
$option = UAFMimicCustomBounty_showOptions 0
AddTextSmall "This mission is harder than the average bounty and should not be taken lightly." bad
FireBest DialogOptionSelected
```
