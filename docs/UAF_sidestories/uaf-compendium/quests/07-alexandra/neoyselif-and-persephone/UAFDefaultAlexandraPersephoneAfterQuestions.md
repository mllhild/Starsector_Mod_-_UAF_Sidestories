# UAFDefaultAlexandraPersephoneAfterQuestions

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1097 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneAfterQuestions`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaSkip`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerSkip](UAFDefaultAlexandraPersephoneQuestionAnswerSkip.md) (option: ""I have no more questions."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaSkip
```

Variables / flags checked: `$option`

## Text shown

> "Done? Very well." With little else to converse about, you awkwardly enjoy your drink with the impenetrable Persephone.

## Images shown

_No image change._

## Player options

- **"Keep it cool"** (`UAFDefaultAlexandraPersephoneAlexandraBack`)
  - Leads to: [UAFDefaultAlexandraPersephoneAlexBackChoices](UAFDefaultAlexandraPersephoneAlexBackChoices.md)
  - Availability: always shown

## Full script

```
#ShowDefaultVisual
```
