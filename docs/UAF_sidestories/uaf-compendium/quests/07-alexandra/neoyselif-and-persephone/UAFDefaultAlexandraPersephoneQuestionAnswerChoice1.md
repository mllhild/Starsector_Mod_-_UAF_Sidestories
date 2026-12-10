# UAFDefaultAlexandraPersephoneQuestionAnswerChoice1

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1030 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice1`

## How it starts / trigger

- **Trigger:** `UAFPersephoneInfoAskHerself`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA.md) (script: "FireAll UAFPersephoneInfoAskHerself")

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Tell me about your combat history.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt1`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer1](UAFDefaultAlexandraPersephoneQuestionAnswer1.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable.md) when `$player.metAskedChoice1`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
