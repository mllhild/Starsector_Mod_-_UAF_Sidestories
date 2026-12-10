# UAFDefaultAlexandraPersephoneQuestionAnswer7a

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1094 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer7a`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt7a`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer7](UAFDefaultAlexandraPersephoneQuestionAnswer7.md) (option: ""What do you mean?"")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt7a
```

Variables / flags checked: `$option`

## Text shown

> "It helps with my hobby." She gives an unsettling smirk.

## Images shown

_No image change._

## Player options

- **""Right...""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt7aEnd`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer7aEnd](UAFDefaultAlexandraPersephoneQuestionAnswer7aEnd.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_capt_persephone FAVORABLE 1
```
