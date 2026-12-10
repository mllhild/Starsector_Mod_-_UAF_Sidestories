# UAFAlexandraGift

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 746 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraGift`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AlexandraGift`.
- **Reached from:**
  - [UAFAlexandraOfferGiftInd](UAFAlexandraOfferGiftInd.md) (option: "Offer gifts to Alexandra Yamato")

## Conditions and variables checked

```
$id == uaf_alexandra
$option == AlexandraGift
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

Also runs: `FireAll AlexandraAvailableGiftOptions` → [UAFAlexandraGiftItem1](UAFAlexandraGiftItem1.md), [UAFAlexandraGiftItem2](UAFAlexandraGiftItem2.md), [UAFAlexandraGiftItem3](UAFAlexandraGiftItem3.md), [UAFAlexandraGiftNevermind](UAFAlexandraGiftNevermind.md)

## Full script

```
FireAll AlexandraAvailableGiftOptions
```
