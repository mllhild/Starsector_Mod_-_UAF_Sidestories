# UAFDefaultAlexandraPersephoneStartDrinccChoicesNo

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1009 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartDrinccChoicesNo`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneDrinkChoicesNo`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartDrinccChoices](UAFDefaultAlexandraPersephoneStartDrinccChoices.md) (option: ""Not right now." (Decline the drink.)")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneDrinkChoicesNo
```

Variables / flags checked: `$option`

## Text shown

> "Don’t like my selection of drinks or something?" She gives an icy look before taking a swig. You hasten to explain you’d prefer to be sober for these discussions. She gives a look of disapproval, then proceeds to down yours as well.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneDrinkChoicesAfter`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter.md)
  - Availability: always shown

## Full script

```
(empty)
```
