# UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont4

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1286 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventReceivedAskCont3`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont3](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont3.md) (option: ""Going somewhere?"")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventReceivedAskCont3
```

Variables / flags checked: `$option`

## Text shown

> "Sadly, duty calls." She gives an apologetic shrug. A few taps on her holophone, and your TriPad pings.
>
> "Here's my Favonius comm ID. Let's keep in touch." She smiles, a little gentler this time, before leaning toward your ear, "Don't be a stranger. You never know when someone might need a favor..." Her soft whispers raise the hairs on your neck.

## Images shown

_No image change._

## Player options

- **"Receive her comm ID details"** (`FavoniusRedFlagEventReceivedAskCont4`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont5](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont5.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "comm ID"
SetPersonHidden uaf_mayu false
```
