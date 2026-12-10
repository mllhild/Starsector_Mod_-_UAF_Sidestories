# UAFDefaultAlexandraPersephoneQuestionAnswerChoice5

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1034 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice5`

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

- **""How did you grow up?""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt5`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer5](UAFDefaultAlexandraPersephoneQuestionAnswer5.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable.md) when `$player.metAskedChoice5`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
