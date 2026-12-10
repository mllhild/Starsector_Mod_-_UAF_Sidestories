# UAFDefaultAlexandraPersephoneQuestionAnswer2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1058 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt2`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice2](UAFDefaultAlexandraPersephoneQuestionAnswerChoice2.md) (option: ""What are your hobbies?"")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt2
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metAskedChoice2 = true
```

## Text shown

> "Do you really want to know?" Persephone’s voice is a soft playful whisper, yet her eyes are full of danger.

## Images shown

_No image change._

## Player options

- **""Yes.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt2a`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer2a](UAFDefaultAlexandraPersephoneQuestionAnswer2a.md)
  - Availability: always shown
- **""Nevermind.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt2End`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer2End](UAFDefaultAlexandraPersephoneQuestionAnswer2End.md)
  - Availability: always shown

## Full script

```
$player.metAskedChoice2 = true
#RemoveOption UAFDefaultAlexandraPersephoneAskNatasyaOpt2
```
