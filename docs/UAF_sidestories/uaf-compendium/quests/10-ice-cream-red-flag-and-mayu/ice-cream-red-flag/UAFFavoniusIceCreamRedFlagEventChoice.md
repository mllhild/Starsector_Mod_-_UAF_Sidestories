# UAFFavoniusIceCreamRedFlagEventChoice

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1267 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventChoice`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventCont`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventIntro](UAFFavoniusIceCreamRedFlagEventIntro.md) (option: "Head to your destination")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventCont
!$global.UAFRedFlagEventMet
```

Variables / flags checked: `$global.UAFRedFlagEventMet`, `$option`

Variables / flags set:

```
$global.UAFRedFlagEventMet = true
```

## Text shown

> The line snakes across the plaza, a testament to the Queen's Gambit's fame. The heat remains as oppressive as ever, yet the crowd waits patiently... until a man with truly outrageous hair saunters to the front of the line.

## Images shown

_No image change._

## Player options

- **""Hey, don't cut the line.""** (`FavoniusRedFlagEventCallHimOut`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventCallout](UAFFavoniusIceCreamRedFlagEventCallout.md)
  - Availability: always shown
- **"Give the man a nice right hook"** (`FavoniusRedFlagResolveItPeacefully`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventPeacefulChoice](UAFFavoniusIceCreamRedFlagEventPeacefulChoice.md)
  - Availability: always shown

## Full script

```
#ShowImageVisual ShowDefaultVisual
$global.UAFRedFlagEventMet = true
```
