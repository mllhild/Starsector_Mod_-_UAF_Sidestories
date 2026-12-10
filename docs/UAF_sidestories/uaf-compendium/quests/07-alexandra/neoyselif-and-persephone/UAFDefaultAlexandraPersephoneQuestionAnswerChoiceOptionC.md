# UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1027 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOptPersonal`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC.md) (option: "Ask about her personal life")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOptPersonal
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFPersephoneInfoAskPersonal` → [UAFDefaultAlexandraPersephoneQuestionAnswerChoice3](UAFDefaultAlexandraPersephoneQuestionAnswerChoice3.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice4](UAFDefaultAlexandraPersephoneQuestionAnswerChoice4.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoicePersonalESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoicePersonalESC.md)

## Full script

```
FireAll UAFPersephoneInfoAskPersonal
```
