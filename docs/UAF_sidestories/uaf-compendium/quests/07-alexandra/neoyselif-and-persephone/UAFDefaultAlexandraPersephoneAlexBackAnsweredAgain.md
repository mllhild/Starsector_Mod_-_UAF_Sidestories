# UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1130 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAgainAskYouLastime`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartIntroAgainCont](UAFDefaultAlexandraPersephoneStartIntroAgainCont.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAgainAskYouLastime
```

Variables / flags checked: `$option`

## Text shown

> "So, what will it be this time? I hope you've think hard enough, captain."

## Images shown

_No image change._

## Player options

- **""I’ve decided to take her on as an officer in my fleet.""** (`UAFDefaultAlexandraPersephoneRecruitChoiceAgainA`)
  - Leads to: [UAFDefaultAlexandraPersephoneRecruitContAgain](UAFDefaultAlexandraPersephoneRecruitContAgain.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneDisableifNeeded2Again](UAFDefaultAlexandraPersephoneDisableifNeeded2Again.md) when `$player.credits < 75000; $id == uaf_alexandra`
    - tooltip: "Spend 75,000 credits and 2 story points."
    - tooltip: "You do not have enough credits."
- **"Decline"** (`UAFDefaultAlexandraPersephoneRecruitChoiceBAgain`)
  - Leads to: [UAFDefaultAlexandraPersephoneChangeMindAgain](UAFDefaultAlexandraPersephoneChangeMindAgain.md)
  - Availability: always shown

Also runs: `FireBest UAFDefaultAlexandraPersephoneRecruitDisable2Again` → [UAFDefaultAlexandraPersephoneDisableifNeeded2Again](UAFDefaultAlexandraPersephoneDisableifNeeded2Again.md), [UAFDefaultAlexandraPersephoneDisableifNeeded2SPAgain](UAFDefaultAlexandraPersephoneDisableifNeeded2SPAgain.md)

## Full script

```
FireBest UAFDefaultAlexandraPersephoneRecruitDisable2Again
SetOptionColor UAFDefaultAlexandraPersephoneRecruitChoiceAgainA "159,233,125,255"
SetTooltip UAFDefaultAlexandraPersephoneRecruitChoiceAgainA "Spend 75,000 credits and 2 story points."
```
