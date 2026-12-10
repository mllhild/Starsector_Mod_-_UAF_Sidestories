# UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1025 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOptHerself`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA.md) (option: "Ask about herself")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOptHerself
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFPersephoneInfoAskHerself` → [UAFDefaultAlexandraPersephoneQuestionAnswerChoice1](UAFDefaultAlexandraPersephoneQuestionAnswerChoice1.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice2](UAFDefaultAlexandraPersephoneQuestionAnswerChoice2.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice5](UAFDefaultAlexandraPersephoneQuestionAnswerChoice5.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice6](UAFDefaultAlexandraPersephoneQuestionAnswerChoice6.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceHerselfESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceHerselfESC.md)

## Full script

```
FireAll UAFPersephoneInfoAskHerself
```
