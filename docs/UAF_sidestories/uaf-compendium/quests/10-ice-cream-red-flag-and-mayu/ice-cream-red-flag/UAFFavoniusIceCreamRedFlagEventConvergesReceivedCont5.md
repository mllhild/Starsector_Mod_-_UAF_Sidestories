# UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont5

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1287 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont5`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventReceivedAskCont4`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont4](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont4.md) (option: "Receive her comm ID details")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventReceivedAskCont4
```

Variables / flags checked: `$option`

## Text shown

> She stands up to leave. "I bid you farewell, $playerName. Till we meet again." She walks away, leaving you to wonder how she managed to get your TriPad ID.

Extra text added by script:

```
AddTextSmall "You have received her comm channel ID." textGrayColor
```

## Images shown

- `HideFirstPerson`

## Player options

- **"Finish your ice cream"** (`FavoniusRedFlagEventReceivedAskCont5`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont6](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont6.md)
  - Availability: always shown

## Full script

```
AddTextSmall "You have received her comm channel ID." textGrayColor
HideFirstPerson
```
