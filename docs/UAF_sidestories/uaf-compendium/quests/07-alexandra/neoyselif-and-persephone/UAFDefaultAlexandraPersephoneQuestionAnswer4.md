# UAFDefaultAlexandraPersephoneQuestionAnswer4

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1079 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt4`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice4](UAFDefaultAlexandraPersephoneQuestionAnswerChoice4.md) (option: ""Do you have any loved ones?"")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt4
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metAskedChoice4 = true
```

## Text shown

> "Do you really want to know?" Her voice slices into your ear, and her eyes glower.

## Images shown

_No image change._

## Player options

- **""Yes.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt4a`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer4a](UAFDefaultAlexandraPersephoneQuestionAnswer4a.md)
  - Availability: always shown
- **""Nevermind.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt4End`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer4End](UAFDefaultAlexandraPersephoneQuestionAnswer4End.md)
  - Availability: always shown

## Full script

```
$player.metAskedChoice4 = true
#RemoveOption UAFDefaultAlexandraPersephoneAskNatasyaOpt4
```
