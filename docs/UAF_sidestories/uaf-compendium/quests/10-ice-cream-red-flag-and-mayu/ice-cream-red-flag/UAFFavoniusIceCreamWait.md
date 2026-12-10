# UAFFavoniusIceCreamWait

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1258 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamWait`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFFavoniusIceCreamWait`.
- **Reached from:**
  - [UAFFavoniusIceCreamStart](UAFFavoniusIceCreamStart.md) (option: "Wait in line patiently")

## Conditions and variables checked

```
$option == UAFFavoniusIceCreamWait
$market.id == uaf_favonius_station_market
!$player.UAFReceivedIceCream
```

Variables / flags checked: `$market.id`, `$option`, `$player.UAFReceivedIceCream`

Variables / flags set:

```
$player.UAFReceivedIceCream = true 7
$global.UAFHasTakenIceCream = true
```

## Text shown

> After what felt like forever, you finally get to the front of the queue. You are greeted with smiles as the people tending to the booth are all wearing beach-wears.
>
> "Hello, here is your free ice cream! Enjoy it, and have a wonderful time on Favonius!"
> A friendly face approaches you and hands you a glass of vanilla ice cream, The Queen's Gambit! It sure looks tasty as you look inside the glass.
>
> "Don't worry! We use hyperinsulated ingredients, so your ice cream will always be cold as long as you don't melt it on purpose!" They said in a cheerful voice.

## Images shown

_No image change._

## Player options

- **"Say thank you and return to the bar."** (`UAFFavoniusIceCreamDone`)
  - Leads to: [UAFFavoniusIceCreamDone](UAFFavoniusIceCreamDone.md)
  - Availability: always shown

## Full script

```
AddRemoveCommodity uaf_vanilla_ice_cream 1
$player.UAFReceivedIceCream = true 7
$global.UAFHasTakenIceCream = true
```
