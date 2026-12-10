# UAFDefaultAlexandraPersephoneQuestionAnswer1End

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1056 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer1End`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt1End`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer1](UAFDefaultAlexandraPersephoneQuestionAnswer1.md) (option: ""That's quite interesting."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt1End
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFPersephoneInfoAsk` → [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC.md), [UAFDefaultAlexandraPersephoneQuestionAnswerSkip](UAFDefaultAlexandraPersephoneQuestionAnswerSkip.md)

## Full script

```
FireAll UAFPersephoneInfoAsk
```
