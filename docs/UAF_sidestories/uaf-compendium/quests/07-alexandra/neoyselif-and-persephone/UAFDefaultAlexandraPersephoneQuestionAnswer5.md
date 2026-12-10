# UAFDefaultAlexandraPersephoneQuestionAnswer5

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1063 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer5`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt5`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice5](UAFDefaultAlexandraPersephoneQuestionAnswerChoice5.md) (option: ""How did you grow up?"")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt5
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metAskedChoice5 = true
```

## Text shown

> "By surviving." She says matter of factly.

## Images shown

_No image change._

## Player options

- **""I see.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt5End`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer5End](UAFDefaultAlexandraPersephoneQuestionAnswer5End.md)
  - Availability: always shown

## Full script

```
$player.metAskedChoice5 = true
#RemoveOption UAFDefaultAlexandraPersephoneAskNatasyaOpt5
```
