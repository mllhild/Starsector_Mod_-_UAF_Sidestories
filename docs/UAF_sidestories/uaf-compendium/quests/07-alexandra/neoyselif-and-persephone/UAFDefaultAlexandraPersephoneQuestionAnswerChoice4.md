# UAFDefaultAlexandraPersephoneQuestionAnswerChoice4

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1050 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice4`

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

- **""Do you have any loved ones?""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt4`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer4](UAFDefaultAlexandraPersephoneQuestionAnswer4.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable.md) when `$player.metAskedChoice4`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
