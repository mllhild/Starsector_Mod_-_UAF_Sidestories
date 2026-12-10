# UAFDefaultAlexandraPersephoneQuestionAnswer1

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1055 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneQuestionAnswer1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAskNatasyaOpt1`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice1](UAFDefaultAlexandraPersephoneQuestionAnswerChoice1.md) (option: ""Tell me about your combat history."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAskNatasyaOpt1
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metAskedChoice1 = true
```

## Text shown

> "I’ve fought in numerous engagements, though most are search and destroy missions. I’ve done patrols as well, though they are quite loathsome."
>
> She hesitates before speaking, eyeing you curiously. Despite her smile, a tense silence occurs, with you left wondering if you did anything to offend her. She finally continues.

## Images shown

_No image change._

## Player options

- **""That's quite interesting.""** (`UAFDefaultAlexandraPersephoneAskNatasyaOpt1End`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestionAnswer1End](UAFDefaultAlexandraPersephoneQuestionAnswer1End.md)
  - Availability: always shown

## Full script

```
$player.metAskedChoice1 = true
#RemoveOption UAFDefaultAlexandraPersephoneAskNatasyaOpt1
```
