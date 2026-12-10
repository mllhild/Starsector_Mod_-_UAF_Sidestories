# UAFDefaultAlexandraPersephoneQuestionAnswerChoice2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1032 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice2`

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

- **""What are your hobbies?""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt2`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer2](UAFDefaultAlexandraPersephoneQuestionAnswer2.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable.md) when `$player.metAskedChoice2`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
