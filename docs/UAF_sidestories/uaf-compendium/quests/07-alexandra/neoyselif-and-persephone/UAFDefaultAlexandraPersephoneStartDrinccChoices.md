# UAFDefaultAlexandraPersephoneStartDrinccChoices

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1006 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartDrinccChoices`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneDrinkChoices`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartCont1](UAFDefaultAlexandraPersephoneStartCont1.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneDrinkChoices
```

Variables / flags checked: `$option`

## Text shown

> "Thanks for meeting me on such short notice." She smiles at you as she finds glasses for the two of you to drink from. She hands you one filled with a clear, golden liquid. 
>
> "Askonia Sunshine, try it."

## Images shown

_No image change._

## Player options

- **""With pleasure." (Accept the drink.)"** (`UAFDefaultAlexandraPersephoneDrinkChoicesYes`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartDrinccChoicesYes](UAFDefaultAlexandraPersephoneStartDrinccChoicesYes.md)
  - Availability: always shown
- **""Not right now." (Decline the drink.)"** (`UAFDefaultAlexandraPersephoneDrinkChoicesNo`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartDrinccChoicesNo](UAFDefaultAlexandraPersephoneStartDrinccChoicesNo.md)
  - Availability: always shown

## Full script

```
(empty)
```
