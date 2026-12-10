# UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1101 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAlexandraBackOpt0`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackChoices](UAFDefaultAlexandraPersephoneAlexBackChoices.md) (option: ""I think we’ll get along well."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAlexandraBackOpt0
```

Variables / flags checked: `$option`

## Text shown

> She chuckles. "I certainly hope so."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneAlexandraAnswered`)
  - Leads to: [UAFDefaultAlexandraPersephoneAlexBackAnswered](UAFDefaultAlexandraPersephoneAlexBackAnswered.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_alexandra COOPERATIVE 1
AdjustRepPerson uaf_capt_persephone FAVORABLE 1
```
