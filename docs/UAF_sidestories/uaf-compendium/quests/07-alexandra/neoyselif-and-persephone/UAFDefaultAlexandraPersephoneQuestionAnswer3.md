# UAFDefaultAlexandraPersephoneQuestionAnswer3

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1070 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt3`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice3](UAFDefaultAlexandraPersephoneQuestionAnswerChoice3.md) (option: ""Tell me about your family."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt3
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metAskedChoice3 = true
```

## Text shown

> "Do you really want to know?" Her voice slices into your ear, and her eyes glower.

## Images shown

_No image change._

## Player options

- **""Yes.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt3a`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer3a](UAFDefaultAlexandraPersephoneQuestionAnswer3a.md)
  - Availability: always shown
- **""Nevermind.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt3End`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer3End](UAFDefaultAlexandraPersephoneQuestionAnswer3End.md)
  - Availability: always shown

## Full script

```
$player.metAskedChoice3 = true
#RemoveOption UAFDefaultAlexandraPersephoneAskNatasyaOpt3
```
