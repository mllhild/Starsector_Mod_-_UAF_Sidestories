# UAFInariGiftItem2

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 764 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFInariGiftItem2`

## How it starts / trigger

- **Trigger:** `InariAvailableGiftOptions`
- **Reached from:**
  - [UAFInariGift](UAFInariGift.md) (script: "FireAll InariAvailableGiftOptions")

## Conditions and variables checked

```
PlayerHasCargo uaf_bakery_product_3 350
!$InariSnackGifted
```

Variables / flags checked: `$InariSnackGifted`

Condition commands: `PlayerHasCargo`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I have a snack package for you""** (`UAFInariSnack`)
  - Leads to: [UAFInariGiftItem2Gifted_1](UAFInariGiftItem2Gifted_1.md), [UAFInariGiftItem2Gifted](UAFInariGiftItem2Gifted.md)
  - Availability: always shown

## Full script

```
(empty)
```
