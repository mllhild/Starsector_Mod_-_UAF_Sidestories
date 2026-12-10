# UAFAlexandraOfferGiftInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 744 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraOfferGiftInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
$player.UAFNiaRecommendation
!$AlexandraGifted
UAFRelationCheck -51 101
```

Variables / flags checked: `$AlexandraGifted`, `$id`, `$player.UAFNiaRecommendation`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Offer gifts to Alexandra Yamato"** (`AlexandraGift`)
  - Leads to: [UAFAlexandraGift](UAFAlexandraGift.md)
  - Availability: always shown

## Full script

```
(empty)
```
