# UAFDefaultAlexandraPersephoneQuestionAnswerChoice0

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1041 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice0`

## How it starts / trigger

- **Trigger:** `UAFPersephoneInfoAskCareer`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB.md) (script: "FireAll UAFPersephoneInfoAskCareer")

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""What are your skills?""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt0`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer0](UAFDefaultAlexandraPersephoneQuestionAnswer0.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable.md) when `$player.metAskedChoice0`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
