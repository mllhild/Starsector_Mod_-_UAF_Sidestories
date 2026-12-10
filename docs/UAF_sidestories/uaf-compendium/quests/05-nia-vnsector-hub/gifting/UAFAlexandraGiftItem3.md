# UAFAlexandraGiftItem3

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 751 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraGiftItem3`

## How it starts / trigger

- **Trigger:** `AlexandraAvailableGiftOptions`
- **Reached from:**
  - [UAFAlexandraGift](UAFAlexandraGift.md) (script: "FireAll AlexandraAvailableGiftOptions")

## Conditions and variables checked

```
PlayerHasCargo uaf_bakery_choco_lava 500
PlayerHasCargo uaf_bakery_product_2 200
!$AlexandraSnackGifted
```

Variables / flags checked: `$AlexandraSnackGifted`

Condition commands: `PlayerHasCargo`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I have a snack package for you""** (`UAFAlexandraSnack`)
  - Leads to: [UAFAlexandraGiftItem3Gifted_1](UAFAlexandraGiftItem3Gifted_1.md), [UAFAlexandraGiftItem3Gifted](UAFAlexandraGiftItem3Gifted.md)
  - Availability: always shown

## Full script

```
(empty)
```
