# UAFDefaultAlexandraPersephoneQuestionAnswer7

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1092 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer7`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt7`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice7](UAFDefaultAlexandraPersephoneQuestionAnswerChoice7.md) (option: ""What do you think of your own ship?"")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt7
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metAskedChoice7 = true
```

## Text shown

> "It serves its purpose." She says bluntly. "And I think it suits me."

## Images shown

_No image change._

## Player options

- **""What do you mean?""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt7a`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer7a](UAFDefaultAlexandraPersephoneQuestionAnswer7a.md)
  - Availability: always shown
- **""I see...""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt7End`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer7End](UAFDefaultAlexandraPersephoneQuestionAnswer7End.md)
  - Availability: always shown

## Full script

```
$player.metAskedChoice7 = true
#RemoveOption UAFDefaultAlexandraPersephoneAskNatasyaOpt7
```
