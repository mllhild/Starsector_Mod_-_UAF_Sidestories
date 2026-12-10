# UAFDefaultAlexandraPersephoneQuestionAnswer7aEnd

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1095 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer7aEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt7aEnd`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer7a](UAFDefaultAlexandraPersephoneQuestionAnswer7a.md) (option: ""Right..."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt7aEnd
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
