# UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont3

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1285 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventReceivedAskCont2`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont2](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont2.md) (option: "Say nothing and keep listening")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventReceivedAskCont2
```

Variables / flags checked: `$option`

## Text shown

> She savors another spoonful of her Queen's Gambit. "This never gets old. Ah! Being off-duty is the best." You watch her relish in delight. You wonder what they put in the ice cream and why it doesn’t melt under the sun.
>
> "Anyway, now that—" Before she can finish her words, a sharp beeping cuts through the air. Mei Yu digs into her bag, pulling out a holophone. "Excuse me." Her tone shifts as she answers, all business. "Hi. Yes, contact was established... Hmm, I understand... I'll be there shortly."
>
> The call ends. She sighs.

## Images shown

_No image change._

## Player options

- **""Going somewhere?""** (`FavoniusRedFlagEventReceivedAskCont3`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont4](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont4.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "130,100,150,255"
SetTextHighlights "Hi, yes, contact established... Hmm, I understand... I'll be there shortly."
```
