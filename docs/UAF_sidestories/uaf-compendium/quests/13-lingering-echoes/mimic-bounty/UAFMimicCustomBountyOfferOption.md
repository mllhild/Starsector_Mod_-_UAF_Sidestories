# UAFMimicCustomBountyOfferOption

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1695 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyOfferOption`

## How it starts / trigger

- **Trigger:** `UAFMimicCustomBounty_option`
- Fired by the game or the mod's Java code whenever `UAFMimicCustomBounty_option` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the anomalous missions"** (`UAFMimicCustomBounty_docket`)
  - Leads to: [UAFMimicCustomBountyOfferTextContact](UAFMimicCustomBountyOfferTextContact.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFMimicCustomBounty_docket "0,165,255,255"
```
