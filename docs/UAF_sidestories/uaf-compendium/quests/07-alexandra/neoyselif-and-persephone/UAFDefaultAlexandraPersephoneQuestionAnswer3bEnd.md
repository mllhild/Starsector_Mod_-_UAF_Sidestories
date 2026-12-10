# UAFDefaultAlexandraPersephoneQuestionAnswer3bEnd

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1075 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer3bEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt3bEnd`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3b](UAFDefaultAlexandraPersephoneQuestionAnswer3b.md) (option: ""Nevermind."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt3bEnd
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
