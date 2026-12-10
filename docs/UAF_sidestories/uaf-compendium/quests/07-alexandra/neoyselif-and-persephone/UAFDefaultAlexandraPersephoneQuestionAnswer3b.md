# UAFDefaultAlexandraPersephoneQuestionAnswer3b

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1074 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer3b`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt3b`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3a](UAFDefaultAlexandraPersephoneQuestionAnswer3a.md) (option: ""Yes."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt3b
```

Variables / flags checked: `$option`

## Text shown

> "You really want to know?" She squeezes tight against the glass. Her eyes seem aglow with ghost-fire.

## Images shown

_No image change._

## Player options

- **""Yes.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt3c`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer3c](UAFDefaultAlexandraPersephoneQuestionAnswer3c.md)
  - Availability: always shown
- **""Nevermind.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt3bEnd`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer3bEnd](UAFDefaultAlexandraPersephoneQuestionAnswer3bEnd.md)
  - Availability: always shown

## Full script

```
(empty)
```
