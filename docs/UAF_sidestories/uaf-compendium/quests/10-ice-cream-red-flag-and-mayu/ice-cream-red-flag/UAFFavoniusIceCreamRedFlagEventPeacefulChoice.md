# UAFFavoniusIceCreamRedFlagEventPeacefulChoice

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1270 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventPeacefulChoice`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagResolveItPeacefully`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventChoice](UAFFavoniusIceCreamRedFlagEventChoice.md) (option: "Give the man a nice right hook")

## Conditions and variables checked

```
$option == FavoniusRedFlagResolveItPeacefully
```

Variables / flags checked: `$option`

## Text shown

> You tap his shoulder. The moment he turns, you unleash a punch – a solid right hook that sends him flying. He crashes to the ground, a stunned look on his face. Rage flares in his eyes as the realization of what just happened sinks in. The crowd, silent only a moment ago, erupts into commotion. Some cheer, others gasp. All eyes are glued to the scene, an undercurrent of excitement buzzing through the air.

## Images shown

_No image change._

## Player options

- **"Continue"** (`FavoniusRedFlagEventCallHimOutConverge`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConverges](UAFFavoniusIceCreamRedFlagEventConverges.md)
  - Availability: always shown

## Full script

```
(empty)
```
