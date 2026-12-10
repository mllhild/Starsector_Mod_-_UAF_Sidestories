# UAFTouristWarMemorialOfferingEnough

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1249 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialOfferingEnough`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialMakeOffering`.
- **Reached from:**
  - [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md) (option: "Make an offering")

## Conditions and variables checked

```
$option == UAFWarMemorialMakeOffering
$player.supplies >= 10
```

Variables / flags checked: `$option`, `$player.supplies`

## Text shown

> You feel moved by the history behind the memorial, the emotions you felt urges you to do something. From the looks of things, a donation of 10 units of supplies would provide a small but measurable form of aid to the war memorial for its maintenance.

## Images shown

_No image change._

## Player options

- **"Give 10 supplies"** (`UAFWarMemorialGiveOffering`)
  - Leads to: [UAFTouristWarMemorialGiveOffering](UAFTouristWarMemorialGiveOffering.md), [UAFTouristWarMemorialGiveOfferingFirstTime](UAFTouristWarMemorialGiveOfferingFirstTime.md)
  - Availability: always shown
- **"Never mind"** (`UAFWarMemorialCancelOffering`)
  - Leads to: [UAFTouristWarMemorialCancelOffering](UAFTouristWarMemorialCancelOffering.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors buttonShortcut
SetTextHighlights 10
```
