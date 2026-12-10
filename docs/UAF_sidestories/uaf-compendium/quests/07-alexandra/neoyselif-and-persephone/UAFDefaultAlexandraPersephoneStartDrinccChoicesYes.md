# UAFDefaultAlexandraPersephoneStartDrinccChoicesYes

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1008 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartDrinccChoicesYes`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneDrinkChoicesYes`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartDrinccChoices](UAFDefaultAlexandraPersephoneStartDrinccChoices.md) (option: ""With pleasure." (Accept the drink.)")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneDrinkChoicesYes
```

Variables / flags checked: `$option`

## Text shown

> "Attaboy!" She clears her glass with ease.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneDrinkChoicesAfter`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_alexandra FRIENDLY 1
```
