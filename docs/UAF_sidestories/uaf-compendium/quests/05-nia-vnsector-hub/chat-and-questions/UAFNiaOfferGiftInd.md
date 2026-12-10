# UAFNiaOfferGiftInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 730 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaOfferGiftInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
!$NiaGifted
UAFRelationCheck -51 101
```

Variables / flags checked: `$NiaGifted`, `$id`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Offer gifts to Nia Aurora"** (`NiaGift`)
  - Leads to: [UAFNiaGift](UAFNiaGift.md)
  - Availability: always shown

## Full script

```
(empty)
```
