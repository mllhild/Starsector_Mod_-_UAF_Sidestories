# UAFDefaultAlexandraPersephoneChangeMindAgain

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1137 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneChangeMindAgain`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneRecruitChoiceBAgain`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain](UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain.md) (option: "Decline")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneRecruitChoiceBAgain
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.AlexandraPersephoneRecruitSecondTime = true
```

## Text shown

> Alexandra gives a deep sigh. "That will not be necessary. I shall tell the Vice Admiral to consider new opportunities. I will find her a satisfactory task soon enough." She starts swiping at her holopad, clearly disinterested in the conversation. "You may go, starfarer."
>
> The Vice Admiral’s holoscreen disappears, not waiting for your reply.
>
> You leave the heavy atmosphere for your ship.

## Images shown

- `HideSecondPerson`

## Player options

- **"Leave"** (`UAFDefaultAlexandraPersephoneRecruitChoiceBEnd`)
  - Leads to: [UAFDefaultAlexandraPersephoneChangeMindEND](UAFDefaultAlexandraPersephoneChangeMindEND.md), [UAFDefaultAlexandraPersephoneChangeMindAgainEND](UAFDefaultAlexandraPersephoneChangeMindAgainEND.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_capt_persephone HOSTILE -5
$global.AlexandraPersephoneRecruitSecondTime = true
HideSecondPerson uaf_capt_persephone
```
