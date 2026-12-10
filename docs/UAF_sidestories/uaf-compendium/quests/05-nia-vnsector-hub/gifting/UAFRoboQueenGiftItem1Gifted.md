# UAFRoboQueenGiftItem1Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 784 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenGiftItem1Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenSnackGift`.
- **Reached from:**
  - [UAFRoboQueenGiftItem1](UAFRoboQueenGiftItem1.md) (option: ""I have arrived with a shipment full of pastries."")

## Conditions and variables checked

```
$option == UAFRoboQueenSnackGift
PlayerHasCargo uaf_bakery_product_3 750
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$UAFRoboQueenSnackGifted = true 90
$UAFRoboQueenGifted = true 5
```

## Text shown

> "Acknowledged, your kind contribution will be noted and shared equally amongst the human staff. I reckon the newly acquired stockpile might last for a couple days depending on the consumption rate." The automata queen paused with whatever she was doing and blessed you with a robotic smile accompanied with what would visually resemble a cute holographic blush on her cheeks. "Thank you for caring about us." However, the blushing smile quickly faded away just as quickly as she went back to her devices.
>
> Perhaps this is her way of showing personal gratitude to you, a very brief moment of what felt like a hidden side of her as she rarely smiled or even interacted with anyone.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$UAFRoboQueenSnackGifted = true 90
$UAFRoboQueenGifted = true 5
AdjustRepActivePerson FRIENDLY 5
AddRemoveCommodity uaf_bakery_product_3 -750 true
```
