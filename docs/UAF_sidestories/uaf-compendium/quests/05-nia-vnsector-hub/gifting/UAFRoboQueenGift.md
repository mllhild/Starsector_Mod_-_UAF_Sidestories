# UAFRoboQueenGift

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 782 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenGift`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenGift`.
- **Reached from:**
  - [UAFRoboQueenOfferGiftInd](UAFRoboQueenOfferGiftInd.md) (option: "Offer gifts to The Robo Queen")

## Conditions and variables checked

```
$id == uaf_roboqueen
$option == UAFRoboQueenGift
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Awaiting input." 
> OR
> "I see, what do you have for me?"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll RoboQueenAvailableGiftOptions` → [UAFRoboQueenGiftItem1](UAFRoboQueenGiftItem1.md), [UAFRoboQueenGiftNevermind](UAFRoboQueenGiftNevermind.md)

## Full script

```
FireAll RoboQueenAvailableGiftOptions
```
