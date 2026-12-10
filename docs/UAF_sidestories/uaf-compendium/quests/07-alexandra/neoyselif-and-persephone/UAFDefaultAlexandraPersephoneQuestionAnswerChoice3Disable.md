# UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1049 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable`

## How it starts / trigger

- **Trigger:** `UAFPersephoneInfoAskPersonal`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC.md) (script: "FireAll UAFPersephoneInfoAskPersonal")

## Conditions and variables checked

```
$player.metAskedChoice3
```

Variables / flags checked: `$player.metAskedChoice3`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFDefaultAlexandraPersephoneAskNatasyaOpt3 "You already asked this question."
SetEnabled UAFDefaultAlexandraPersephoneAskNatasyaOpt3 false
```
