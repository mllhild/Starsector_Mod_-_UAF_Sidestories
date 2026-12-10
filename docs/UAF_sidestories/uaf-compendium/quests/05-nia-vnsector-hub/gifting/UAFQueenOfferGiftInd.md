# UAFQueenOfferGiftInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 772 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenOfferGiftInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_queen score:100
!$UAFQueenGifted
UAFRelationCheck -51 101
```

Variables / flags checked: `$UAFQueenGifted`, `$id`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Offer gifts to Queen Aeria"** (`UAFQueenGift`)
  - Leads to: [UAFQueenGift](UAFQueenGift.md)
  - Availability: always shown

## Full script

```
(empty)
```
