# UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1051 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable`

## How it starts / trigger

- **Trigger:** `UAFPersephoneInfoAskPersonal`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC.md) (script: "FireAll UAFPersephoneInfoAskPersonal")

## Conditions and variables checked

```
$player.metAskedChoice4
```

Variables / flags checked: `$player.metAskedChoice4`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFDefaultAlexandraPersephoneAskNatasyaOpt4 "You already asked this question."
SetEnabled UAFDefaultAlexandraPersephoneAskNatasyaOpt4 false
```
