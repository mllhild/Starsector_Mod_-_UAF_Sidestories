# UAFssatOfferOption

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 961 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFssatOfferOption`

## How it starts / trigger

- **Trigger:** `UAFAlexandraSpysatDeploymentMission_option`
- Fired by the game or the mod's Java code whenever `UAFAlexandraSpysatDeploymentMission_option` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about deploying the observation package (Special)"** (`uaf_ssat_start`)
  - Leads to: [UAFssatOfferTextContact](UAFssatOfferTextContact.md)
  - Availability: always shown

## Full script

```
SetOptionColor uaf_ssat_start highlight
```
