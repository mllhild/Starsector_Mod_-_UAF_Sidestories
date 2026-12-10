# UAFDefaultAlexandraPersephoneQuestionAnswer0

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1089 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer0`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt0`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice0](UAFDefaultAlexandraPersephoneQuestionAnswerChoice0.md) (option: ""What are your skills?"")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt0
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metAskedChoice0 = true
```

## Text shown

> You carefully peruse each detail of her skills. You ask her more questions to establish where her capabilities lie.

## Images shown

_No image change._

## Player options

- **""You're quite the officer.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt0End`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer0End](UAFDefaultAlexandraPersephoneQuestionAnswer0End.md)
  - Availability: always shown

## Full script

```
$player.metAskedChoice0 = true
#RemoveOption UAFDefaultAlexandraPersephoneAskNatasyaOpt0
UAFOfficerSpecial uaf_capt_persephone
```
