# UAFDefaultAlexandraPersephoneQuestionAnswer6

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1066 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer6`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt6`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice6](UAFDefaultAlexandraPersephoneQuestionAnswerChoice6.md) (option: ""Tell me about yourself."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt6
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metAskedChoice6 = true
```

## Text shown

> "You already know my name. What else is there to talk about?"

## Images shown

_No image change._

## Player options

- **""Right, haha...""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt6End`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer6End](UAFDefaultAlexandraPersephoneQuestionAnswer6End.md)
  - Availability: always shown

## Full script

```
$player.metAskedChoice6 = true
#RemoveOption UAFDefaultAlexandraPersephoneAskNatasyaOpt6
```
