# UAFQueenGift

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 773 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenGift`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenGift`.
- **Reached from:**
  - [UAFQueenOfferGiftInd](UAFQueenOfferGiftInd.md) (option: "Offer gifts to Queen Aeria")

## Conditions and variables checked

```
$id == uaf_queen
$option == UAFQueenGift
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "What is it?"
> OR
> "What do you want?"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll QueenAvailableGiftOptions` → [UAFQueenGiftItem1](UAFQueenGiftItem1.md), [UAFQueenGiftNevermind](UAFQueenGiftNevermind.md)

## Full script

```
FireAll QueenAvailableGiftOptions
```
