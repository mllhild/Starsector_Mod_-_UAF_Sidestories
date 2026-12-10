# UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1042 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable`

## How it starts / trigger

- **Trigger:** `UAFPersephoneInfoAskCareer`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB.md) (script: "FireAll UAFPersephoneInfoAskCareer")

## Conditions and variables checked

```
$player.metAskedChoice0
```

Variables / flags checked: `$player.metAskedChoice0`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFDefaultAlexandraPersephoneAskNatasyaOpt0 "You already asked this question."
SetEnabled UAFDefaultAlexandraPersephoneAskNatasyaOpt0 false
```
