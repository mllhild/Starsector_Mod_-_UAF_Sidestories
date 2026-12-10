# UAFDefaultAlexandraPersephoneQuestionAnswer4b

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1083 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer4b`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt4b`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4a](UAFDefaultAlexandraPersephoneQuestionAnswer4a.md) (option: ""Yes."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt4b
```

Variables / flags checked: `$option`

## Text shown

> "You really want to know?" She squeezes tight against the glass. Her eyes seem aglow with ghost-fire.

## Images shown

_No image change._

## Player options

- **""Yes.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt4c`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer4c](UAFDefaultAlexandraPersephoneQuestionAnswer4c.md)
  - Availability: always shown
- **""Nevermind.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt4bEnd`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer4bEnd](UAFDefaultAlexandraPersephoneQuestionAnswer4bEnd.md)
  - Availability: always shown

## Full script

```
(empty)
```
