# UAFFavoniusIceCreamWaitDenied

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1259 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamWaitDenied`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFFavoniusIceCreamWait`.
- **Reached from:**
  - [UAFFavoniusIceCreamStart](UAFFavoniusIceCreamStart.md) (option: "Wait in line patiently")

## Conditions and variables checked

```
$option == UAFFavoniusIceCreamWait
$market.id == uaf_favonius_station_market
$player.UAFReceivedIceCream
```

Variables / flags checked: `$market.id`, `$option`, `$player.UAFReceivedIceCream`

## Text shown

> "Welcome, here you- ...wait a minute. I remember you!" said the ice cream vendor. "Hey! You can't just pretend to be someone else and get more free ice cream! You could at least get a better disguise than a pair of oversized glasses and a plastic nose!" she yelled. Everyone's eyes were suddenly on you; a death glare that was only made worse by the innate Auroran respect for dessert etiquette.
>
> You realize that these tourists may be more dangerous than space pirates if you make another false move.

## Images shown

_No image change._

## Player options

- **"Escape From Favonius and extract through this conveniently placed exit point."** (`UAFFavoniusIceCreamDone`)
  - Leads to: [UAFFavoniusIceCreamDone](UAFFavoniusIceCreamDone.md)
  - Availability: always shown

## Full script

```
(empty)
```
