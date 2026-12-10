# UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1014 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont2`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont2
```

Variables / flags checked: `$option`

## Text shown

> "Well, I’m sure you two have a lot to discuss. I shall leave you two to get acquainted."
>
> She goes to the bar to prepare some drinks for you both before leaving. Alexandra exits, taking a bottle with her.

## Images shown

- `HideFirstPerson`

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneQuestionStart`)
  - Leads to: [UAFDefaultAlexandraPersephoneQuestions](UAFDefaultAlexandraPersephoneQuestions.md)
  - Availability: always shown

## Full script

```
#ShowDefaultVisual
HideFirstPerson
#BeginConversation uaf_capt_persephone true true
```
