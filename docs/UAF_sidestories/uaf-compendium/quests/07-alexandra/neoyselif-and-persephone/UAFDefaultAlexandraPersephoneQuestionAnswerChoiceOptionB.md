# UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1026 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOptCareer`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB.md) (option: "Ask about her military career")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOptCareer
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFPersephoneInfoAskCareer` → [UAFDefaultAlexandraPersephoneQuestionAnswerChoice0](UAFDefaultAlexandraPersephoneQuestionAnswerChoice0.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice7](UAFDefaultAlexandraPersephoneQuestionAnswerChoice7.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceCareerfESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceCareerfESC.md)

## Full script

```
FireAll UAFPersephoneInfoAskCareer
```
