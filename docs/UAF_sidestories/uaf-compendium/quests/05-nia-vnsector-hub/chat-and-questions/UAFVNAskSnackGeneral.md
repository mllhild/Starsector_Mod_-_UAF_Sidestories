# UAFVNAskSnackGeneral

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 718 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskSnackGeneral`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskSnackOption`.
- **Reached from:**
  - [UAFVNAskSnackInd](UAFVNAskSnackInd.md) (option: ""What's your favourite snack?"")

## Conditions and variables checked

```
$option == UAFVNAskSnackOption
```

Variables / flags checked: `$option`

## Text shown

> "Favorite snack? No, I'm not interested in that."

## Images shown

_No image change._

## Player options

- **""Okay.""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
(empty)
```
