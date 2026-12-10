# UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1037 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable`

## How it starts / trigger

- **Trigger:** `UAFPersephoneInfoAskHerself`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA.md) (script: "FireAll UAFPersephoneInfoAskHerself")

## Conditions and variables checked

```
$player.metAskedChoice6
```

Variables / flags checked: `$player.metAskedChoice6`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFDefaultAlexandraPersephoneAskNatasyaOpt6 "You already asked this question."
SetEnabled UAFDefaultAlexandraPersephoneAskNatasyaOpt6 false
```
