# UAFInariOfferGiftInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 758 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFInariOfferGiftInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_inari score:100
!$InariGifted
UAFRelationCheck -51 101
```

Variables / flags checked: `$InariGifted`, `$id`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Offer gifts to Inari"** (`InariGift`)
  - Leads to: [UAFInariGift](UAFInariGift.md)
  - Availability: always shown

## Full script

```
(empty)
```
