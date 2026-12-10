# UAFQueenGiftItem1Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 775 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenGiftItem1Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenSnackGift`.
- **Reached from:**
  - [UAFQueenGiftItem1](UAFQueenGiftItem1.md) (option: ""I have arrived with the requested pastries, your highness."")

## Conditions and variables checked

```
$option == UAFQueenSnackGift
PlayerHasCargo uaf_bakery_choco_lava 400
PlayerHasCargo uaf_bakery_product_2 200
PlayerHasCargo uaf_bakery_product_3 200
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$UAFQueenSnackGifted = true 90
$UAFQueenGifted = true 5
```

## Text shown

> "I'm impressed, you actually did it even though it's practically unnecessary and probably unworthy of your time. Very well, Starfarer - you have my team's gratitude and my personal thanks." Aeria nodded and smiled as she ordered her staff to accept and distribute the pastries to everyone in the building. 
>
> As you're about to leave the office, you briefly heard her as the door closes behind you. "Maybe they're right about you, you're.. different from the others."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$UAFQueenSnackGifted = true 90
$UAFQueenGifted = true 5
AdjustRepActivePerson FRIENDLY 10
AddRemoveCommodity uaf_bakery_choco_lava -400 true
AddRemoveCommodity uaf_bakery_product_2 -200 true
AddRemoveCommodity uaf_bakery_product_3 -200 true
```
