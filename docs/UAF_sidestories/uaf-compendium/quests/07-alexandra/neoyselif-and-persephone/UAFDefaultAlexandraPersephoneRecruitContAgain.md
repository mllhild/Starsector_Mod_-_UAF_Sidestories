# UAFDefaultAlexandraPersephoneRecruitContAgain

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1135 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneRecruitContAgain`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneRecruitChoiceAgainA`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain](UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain.md) (option: ""I’ve decided to take her on as an officer in my fleet."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneRecruitChoiceAgainA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.AlexandraPersephoneRecruitSecondTime = true
```

## Text shown

> "Excellent! You won’t regret it." Alexandra downs a glass in celebration.

## Images shown

- Sound/music: `PlayCustomSFX SFXStoryPointsSpent`

## Player options

- **""I hope so too.""** (`UAFDefaultAlexandraPersephoneRecruitChoiceACont`)
  - Leads to: [UAFDefaultAlexandraPersephoneRecruitCont1](UAFDefaultAlexandraPersephoneRecruitCont1.md)
  - Availability: always shown

## Full script

```
$global.AlexandraPersephoneRecruitSecondTime = true
AddRemoveCommodity credits -75000
UAFVN SpendStoryPoints 2
PlayCustomSFX SFXStoryPointsSpent
```
