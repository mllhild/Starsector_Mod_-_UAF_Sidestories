# UAFDefaultAlexandraPersephoneQuestionAnswer7End

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1093 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer7End`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt7End`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer7](UAFDefaultAlexandraPersephoneQuestionAnswer7.md) (option: ""I see..."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt7End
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
