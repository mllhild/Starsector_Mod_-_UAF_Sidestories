# UAFDefaultAlexandraPersephoneQuestionAnswerChoice7

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1043 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswerChoice7`

## How it starts / trigger

- **Trigger:** `UAFPersephoneInfoAskCareer`
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB.md) (script: "FireAll UAFPersephoneInfoAskCareer")

## Conditions and variables checked

```
UAFHasShip uaf_yrn_persephone_natasya
```

Condition commands: `UAFHasShip`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""What do you think of your own ship?""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt7`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer7](UAFDefaultAlexandraPersephoneQuestionAnswer7.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable.md) when `$player.metAskedChoice7`
    - tooltip: "You already asked this question."

## Full script

```
(empty)
```
