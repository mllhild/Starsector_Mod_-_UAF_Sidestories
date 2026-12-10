# UAFFavoniusIceCreamStart

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1257 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFFavoniusIceCream_start`.
- **Reached from:**
  - [UAFFavoniusIceCream](UAFFavoniusIceCream.md) (bar event: "Check out a crowded booth at the Favonius Beach.")

## Conditions and variables checked

```
$option == UAFFavoniusIceCream_start
$market.id == uaf_favonius_station_market
```

Variables / flags checked: `$market.id`, `$option`

## Text shown

> People left and right are lining up to wait for their turn to approach the booth. You also occassionally see meteor showers and shipwrecks blazing in the skies above. A combination of strict anti-piracy measures and disregard for civilian aerospace laws both blessed and cursed the ridiculously popular tourist attraction. On the ground however, most are behaving pretty well... for a Favonius tourist at least. Others are becoming impatient and beginning to take things into their hands.
>
> Nevertheless, the local Favonius Security Services are taking the manner seriously and ensuring that everyone is safe and able to enjoy the paradise world freely. "Don't mind fireworks, people. The lights in the sky are just for you tourists to enjoy!" One of the promoters addressed the crowds.
>
> You're not sure whether to feel safe or concerned, but it was be in your best interest to just wait in queue for that fabled ice cream that seemed to be worth killing and dying for. 
>
> The front sign of the booth read "Queen's Gambit Ice Cream for Free!" There is also a smaller sign that says. "Don't forget to invest in local Auroran salvage companies!" A coin-sized shard of space debris pierced the sign as you finished reading it.

## Images shown

_No image change._

## Player options

- **"Wait in line patiently"** (`UAFFavoniusIceCreamWait`)
  - Leads to: [UAFFavoniusIceCreamWait](UAFFavoniusIceCreamWait.md), [UAFFavoniusIceCreamWaitDenied](UAFFavoniusIceCreamWaitDenied.md)
  - Availability: always shown
- **"Nevermind"** (`UAFFavoniusIceCreamDone`)
  - Leads to: [UAFFavoniusIceCreamDone](UAFFavoniusIceCreamDone.md)
  - Availability: always shown

## Full script

```
(empty)
```
