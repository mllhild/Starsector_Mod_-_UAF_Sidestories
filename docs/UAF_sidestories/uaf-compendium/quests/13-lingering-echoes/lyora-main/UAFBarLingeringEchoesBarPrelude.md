# UAFBarLingeringEchoesBarPrelude

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1607 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarPrelude`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionPartOnePrelude`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md) (bar event: "Enter the VIP Section")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionPartOnePrelude
```

Variables / flags checked: `$option`

## Text shown

> This primary mission is a time sensitive situation and considered to be hard difficulty. Do you want to proceed?

## Images shown

_No image change._

## Player options

- **"Proceed"** (`UAFLingeringEchoesMissionPartOneVarA_BarEvent`)
  - Leads to: [UAFBarLingeringEchoesBarStartVarA](UAFBarLingeringEchoesBarStartVarA.md)
  - Availability: always shown
- **"Go back"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlightColors bad
SetTextHighlights "This primary mission is a time sensitive situation and considered to be hard difficulty. Do you want to proceed?"
```
