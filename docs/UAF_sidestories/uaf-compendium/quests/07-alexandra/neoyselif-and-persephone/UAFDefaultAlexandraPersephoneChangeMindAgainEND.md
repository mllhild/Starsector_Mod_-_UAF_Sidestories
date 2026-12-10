# UAFDefaultAlexandraPersephoneChangeMindAgainEND

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1138 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneChangeMindAgainEND`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneRecruitChoiceBEnd`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneChangeMind](UAFDefaultAlexandraPersephoneChangeMind.md) (option: "Leave")
  - [UAFDefaultAlexandraPersephoneChangeMindAgain](UAFDefaultAlexandraPersephoneChangeMindAgain.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneRecruitChoiceBEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
DismissDialog
```
