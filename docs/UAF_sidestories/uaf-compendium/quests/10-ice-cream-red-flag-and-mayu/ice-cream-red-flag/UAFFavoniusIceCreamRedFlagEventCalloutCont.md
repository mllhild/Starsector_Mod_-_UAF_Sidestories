# UAFFavoniusIceCreamRedFlagEventCalloutCont

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1269 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventCalloutCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventCallHimOutCont`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventCallout](UAFFavoniusIceCreamRedFlagEventCallout.md) (option: "Push him away")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventCallHimOutCont
```

Variables / flags checked: `$option`

## Text shown

> You shove back harder than expected. The man staggers, loses his footing, and lands with an undignified thud. The look he shoots you could melt steel. "That's it! I'm gonna kill you!" he bellows, scrambling to his feet. His face is now purple with rage. You've just started a full-blown brawl over a place in line.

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
