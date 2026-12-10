# UAFDefaultAlexandraPersephoneQuestionAnswer3c

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1076 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer3c`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt3c`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3b](UAFDefaultAlexandraPersephoneQuestionAnswer3b.md) (option: ""Yes."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt3c
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.insistedFamily = true
```

## Text shown

> "Pity." There are cold daggers in her smile. "How you managed to gain Alexandra’s favor is quite the mystery, considering your obtuseness."

## Images shown

_No image change._

## Player options

- **""...""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt3cEnd`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer3cEnd](UAFDefaultAlexandraPersephoneQuestionAnswer3cEnd.md)
  - Availability: always shown

## Full script

```
$player.insistedFamily = true
AdjustRepPerson uaf_capt_persephone SUSPICIOUS -5
```
