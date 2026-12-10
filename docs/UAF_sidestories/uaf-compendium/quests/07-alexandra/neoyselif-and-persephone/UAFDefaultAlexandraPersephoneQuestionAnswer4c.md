# UAFDefaultAlexandraPersephoneQuestionAnswer4c

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1085 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer4c`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt4c`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4b](UAFDefaultAlexandraPersephoneQuestionAnswer4b.md) (option: ""Yes."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt4c
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.insistedLovedOnes = true
```

## Text shown

> "Enough!" Her voice is deceptively soft. The smiling officer squints ever so slightly. "I believe this conversation is at an end."

## Images shown

_No image change._

## Player options

- **""...""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt4cEnd`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer4cEnd](UAFDefaultAlexandraPersephoneQuestionAnswer4cEnd.md)
  - Availability: always shown

## Full script

```
$player.insistedLovedOnes = true
AdjustRepPerson uaf_capt_persephone HOSTILE -10
```
