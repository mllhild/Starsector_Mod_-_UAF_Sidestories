# UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG2

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1280 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventReceiveIceCream2`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventConvergesCont8](UAFFavoniusIceCreamRedFlagEventConvergesCont8.md) (option: ""Thank you."")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventReceiveIceCream2
```

Variables / flags checked: `$option`

## Text shown

> "You're welcome." She gives you a vacant grin. Her strange expression returns to her previous gentleness as she looks for a place for the two of you to sit.
>
> She finds you a vacant bench to sit on. The cold sweetness of the famous ice cream starkly contrasts with the questions churning in your mind. As you eat, you study her from the corner of your eye.  What's her play here?  Finally, you muster up the courage.

## Images shown

_No image change._

## Player options

- **""Who exactly are you?""** (`FavoniusRedFlagEventReceivedAsk`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_mayu FAVORABLE 1
```
