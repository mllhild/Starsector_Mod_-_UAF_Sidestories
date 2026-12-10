# UAFDefaultAlexandraPersephoneQuestionAnswer4a

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1081 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer4a`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt4a`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4](UAFDefaultAlexandraPersephoneQuestionAnswer4.md) (option: ""Yes."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt4a
```

Variables / flags checked: `$option`

## Text shown

> "Truly?" She asks, inching closer, her smile slightly too wide to be natural.

## Images shown

_No image change._

## Player options

- **""Yes.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt4b`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer4b](UAFDefaultAlexandraPersephoneQuestionAnswer4b.md)
  - Availability: always shown
- **""Nevermind.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt4aEnd`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer4aEnd](UAFDefaultAlexandraPersephoneQuestionAnswer4aEnd.md)
  - Availability: always shown

## Full script

```
(empty)
```
