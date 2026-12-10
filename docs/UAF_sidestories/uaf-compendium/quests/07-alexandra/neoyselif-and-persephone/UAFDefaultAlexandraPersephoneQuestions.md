# UAFDefaultAlexandraPersephoneQuestions

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1015 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestions`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneQuestionStart`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneQuestionStart
```

Variables / flags checked: `$option`

## Text shown

> The Vice Admiral turns around. Her smile is mirthless as she strides toward you. At around a hundred, seventy centimeters tall, she commands a frightening appearance, her shoes clacking like a gavel on the metal floor. Witchly eyes study you for a moment. When she finally speaks, her voice is like a cold knife.
>
> "So you’re her famous busy bee? Come, I’d rather we get this over with." She places herself on one of the barstools.

## Images shown

_No image change._

## Player options

- **""Okay.""** (`UAFDefaultAlexandraPersephoneQuestionStartChoices`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionsChoices](UAFDefaultAlexandraPersephoneQuestionsChoices.md)
  - Availability: always shown

## Full script

```
(empty)
```
