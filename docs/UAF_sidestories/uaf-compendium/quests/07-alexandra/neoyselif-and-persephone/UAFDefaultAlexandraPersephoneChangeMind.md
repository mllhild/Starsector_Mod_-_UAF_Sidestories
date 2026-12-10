# UAFDefaultAlexandraPersephoneChangeMind

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1122 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneChangeMind`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneRecruitChoiceB`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackAnswered](UAFDefaultAlexandraPersephoneAlexBackAnswered.md) (option: ""I’ll consider it. Please give me more time to decide."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneRecruitChoiceB
```

Variables / flags checked: `$option`

## Text shown

> Alexandra sighs. "Of course you would need to think it over. Very well. Don’t take too long."

## Images shown

_No image change._

## Player options

- **"Leave"** (`UAFDefaultAlexandraPersephoneRecruitChoiceBEnd`)
  - Leads to: [UAFDefaultAlexandraPersephoneChangeMindEND](UAFDefaultAlexandraPersephoneChangeMindEND.md), [UAFDefaultAlexandraPersephoneChangeMindAgainEND](UAFDefaultAlexandraPersephoneChangeMindAgainEND.md)
  - Availability: always shown

## Full script

```
(empty)
```
