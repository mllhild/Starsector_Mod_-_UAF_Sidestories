# UAFDefaultAlexandraPersephoneStartIntroAgain

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1127 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartIntroAgain`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneStartOptionAgain`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneContentAgain](UAFDefaultAlexandraPersephoneContentAgain.md) (option: "Ask about Persephone")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneStartOptionAgain
!$global.AlexandraPersephoneRecruitSecondTime
```

Variables / flags checked: `$global.AlexandraPersephoneRecruitSecondTime`, `$option`

## Text shown

> "Ah, $playerName. I hope you can conclude the matter of taking Persephone into your fleet." Her voice is hopeful, but her face clearly has a hint of irritation.
>
> "The Vice Admiral’s patience is at an end, and frankly so is mine."

## Images shown

_No image change._

## Player options

- **""I understand.""** (`UAFDefaultAlexandraPersephoneStartOptionAgainCont`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartIntroAgainCont](UAFDefaultAlexandraPersephoneStartIntroAgainCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
