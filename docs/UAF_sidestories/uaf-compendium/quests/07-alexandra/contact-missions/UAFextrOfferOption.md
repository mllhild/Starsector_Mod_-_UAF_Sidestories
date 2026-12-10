# UAFextrOfferOption

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 947 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFextrOfferOption`

## How it starts / trigger

- **Trigger:** `UAFAlexandraExtractionMission_option`
- Fired by the game or the mod's Java code whenever `UAFAlexandraExtractionMission_option` runs and the conditions below are true.

## Conditions and variables checked

```
$extr_variation == COLONY
```

Variables / flags checked: `$extr_variation`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Auroran operative rescue mission (Special)"** (`uaf_extr_start`)
  - Leads to: [UAFextrOfferTextContact](UAFextrOfferTextContact.md)
  - Availability: always shown

## Full script

```
SetOptionColor uaf_extr_start highlight
```
