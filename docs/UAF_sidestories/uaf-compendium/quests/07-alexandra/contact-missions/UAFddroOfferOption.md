# UAFddroOfferOption

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 953 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFddroOfferOption`

## How it starts / trigger

- **Trigger:** `UAFAlexandraDeadDropMission_option`
- Fired by the game or the mod's Java code whenever `UAFAlexandraDeadDropMission_option` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the secret package delivery (Special)"** (`uaf_ddro_start`)
  - Leads to: [UAFddroOfferTextContact1](UAFddroOfferTextContact1.md)
  - Availability: always shown

## Full script

```
SetOptionColor uaf_ddro_start highlight
```
