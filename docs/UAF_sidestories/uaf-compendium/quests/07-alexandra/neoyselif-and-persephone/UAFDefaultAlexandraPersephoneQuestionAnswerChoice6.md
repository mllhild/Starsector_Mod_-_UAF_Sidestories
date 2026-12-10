# UAFDefaultAlexandraPersephoneQuestionAnswerChoice6

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1036 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice6`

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

- **""Tell me about yourself.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt6`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer6](UAFDefaultAlexandraPersephoneQuestionAnswer6.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable.md) when `$player.metAskedChoice6`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
