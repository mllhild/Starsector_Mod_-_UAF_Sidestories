# UAFDefaultAlexandraPersephoneQuestionAnswerChoice3

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1048 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice3`

## How it starts / trigger

- **Trigger:** `UAFPersephoneInfoAskPersonal`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC.md) (script: "FireAll UAFPersephoneInfoAskPersonal")

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Tell me about your family.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt3`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer3](UAFDefaultAlexandraPersephoneQuestionAnswer3.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable.md) when `$player.metAskedChoice3`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
