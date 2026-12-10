# UAFInariGiftItem1Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 762 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFInariGiftItem1Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFInariCake`.
- **Reached from:**
  - [UAFInariGiftItem1](UAFInariGiftItem1.md) (option: ""Would you like a cake I brought from New Aurora?"")

## Conditions and variables checked

```
$option == UAFInariCake
PlayerHasCargo uaf_bakery_choco_lava
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$InariGifted = true 5
```

## Text shown

> Her ears flutter upward at the words chocolate as you get her attention "Awwww, you shouldn't captain.~" She graciously extends her thanks as she accepts your gift with care, briefly holding your hand before letting go. "You are kind as you are generous Sir, I will be sure to enjoy these on my break." 
> OR
> "Is that? Chocolate?" Her tail shoots up as her surprised face turns into a gleeful smile "Oh thank the Stars, I've been having cravings lately for something like this!" She hastily accepts your gift, places it on her desk, and opens the box immediately. "Just one little bite for later. My thanks, Captain."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$InariGifted = true 5
AdjustRepActivePerson FRIENDLY 10
AddRemoveCommodity uaf_bakery_choco_lava -1 true
```
