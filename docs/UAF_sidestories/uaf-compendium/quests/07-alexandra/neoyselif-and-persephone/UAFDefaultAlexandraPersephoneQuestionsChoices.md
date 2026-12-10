# UAFDefaultAlexandraPersephoneQuestionsChoices

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1017 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionsChoices`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneQuestionStartChoices`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestions](UAFDefaultAlexandraPersephoneQuestions.md) (option: ""Okay."")
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceHerselfESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceHerselfESC.md) (option: "Back")
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceCareerfESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceCareerfESC.md) (option: "Back")
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoicePersonalESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoicePersonalESC.md) (option: "Back")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneQuestionStartChoices
```

Variables / flags checked: `$option`

## Text shown

> "So, what do you want to know?" She stares at you, unamused.
> OR
> "What else do you to want know? Be quick; I don't have the luxury of time to fool around."
> OR
> "Ask me anything you'd like to know."
>
> "However-" With an icy stare, she continue. "Tread carefully for there are questions not meant to be asked."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAFPersephoneInfoAsk` → [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB.md), [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC.md), [UAFDefaultAlexandraPersephoneQuestionAnswerSkip](UAFDefaultAlexandraPersephoneQuestionAnswerSkip.md)

## Full script

```
FireAll UAFPersephoneInfoAsk
```
