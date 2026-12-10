# UAFInariGift

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 760 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFInariGift`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `InariGift`.
- **Reached from:**
  - [UAFInariOfferGiftInd](UAFInariOfferGiftInd.md) (option: "Offer gifts to Inari")

## Conditions and variables checked

```
$id == uaf_inari
$option == InariGift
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

Also runs: `FireAll InariAvailableGiftOptions` → [UAFInariGiftItem1](UAFInariGiftItem1.md), [UAFInariGiftItem2](UAFInariGiftItem2.md), [UAFInariGiftNevermind](UAFInariGiftNevermind.md)

## Full script

```
FireAll InariAvailableGiftOptions
```
