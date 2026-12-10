# UAFDefaultAlexandraPersephoneAlexBackAnswered

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1111 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneAlexBackAnswered`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAlexandraAnswered`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0.md) (option: "Continue")
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedFamily](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedFamily.md) (option: "Continue")
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedLoved](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedLoved.md) (option: "Continue")
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice.md) (option: "Continue")
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1.md) (option: "Continue")
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedFamily](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedFamily.md) (option: "Continue")
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedLoved](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedLoved.md) (option: "Continue")
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAlexandraAnswered
```

Variables / flags checked: `$option`

## Text shown

> "And the final decision?"

## Images shown

_No image change._

## Player options

- **""I’ve decided to take her on as an officer in my fleet.""** (`UAFDefaultAlexandraPersephoneRecruitChoiceA`)
  - Leads to: [UAFDefaultAlexandraPersephoneRecruitCont](UAFDefaultAlexandraPersephoneRecruitCont.md)
  - Availability:
    - set disabled by [UAFDefaultAlexandraPersephoneDisableifNeeded2](UAFDefaultAlexandraPersephoneDisableifNeeded2.md) when `$player.credits < 75000; $id == uaf_alexandra`
    - set disabled by [UAFDefaultAlexandraPersephoneDisableifNeeded2SP](UAFDefaultAlexandraPersephoneDisableifNeeded2SP.md) when `!UAFPlayerFleet checkStoryPoint 2; $id == uaf_alexandra`
    - set disabled by [UAFDefaultAlexandraPersephoneDisableifNeeded2SPAgain](UAFDefaultAlexandraPersephoneDisableifNeeded2SPAgain.md) when `!UAFPlayerFleet checkStoryPoint 2; $id == uaf_alexandra`
    - tooltip: "Spend 75,000 credits and 2 story points."
    - tooltip: "You do not have enough credits."
    - tooltip: "You do not have enough story points."
    - tooltip: "You do not have enough story points."
- **""I’ll consider it. Please give me more time to decide.""** (`UAFDefaultAlexandraPersephoneRecruitChoiceB`)
  - Leads to: [UAFDefaultAlexandraPersephoneChangeMind](UAFDefaultAlexandraPersephoneChangeMind.md)
  - Availability: always shown

Also runs: `FireBest UAFDefaultAlexandraPersephoneRecruitDisable2` → [UAFDefaultAlexandraPersephoneDisableifNeeded2](UAFDefaultAlexandraPersephoneDisableifNeeded2.md), [UAFDefaultAlexandraPersephoneDisableifNeeded2SP](UAFDefaultAlexandraPersephoneDisableifNeeded2SP.md)

## Full script

```
FireBest UAFDefaultAlexandraPersephoneRecruitDisable2
SetOptionColor UAFDefaultAlexandraPersephoneRecruitChoiceA "159,233,125,255"
SetTooltip UAFDefaultAlexandraPersephoneRecruitChoiceA "Spend 75,000 credits and 2 story points."
```
