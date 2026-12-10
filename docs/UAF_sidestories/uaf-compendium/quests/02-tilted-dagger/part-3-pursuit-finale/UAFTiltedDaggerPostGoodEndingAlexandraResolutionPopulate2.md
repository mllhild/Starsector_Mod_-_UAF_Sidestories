# UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 459 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2`

## How it starts / trigger

- **Trigger:** `UAF_VNSectorDiscussionOptions`
- Fired by the game or the mod's Java code whenever `UAF_VNSectorDiscussionOptions` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
$id == uaf_alexandra
$player.UAFNiaRecommendation
$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderVoluntary
!$player.UAFTiltedDaggerPostGoodEndingAlexandraOfferAcceptDecline
```

Variables / flags checked: `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderVoluntary`, `$id`, `$player.UAFNiaRecommendation`, `$player.UAFTiltedDaggerPostGoodEndingAlexandraOfferAcceptDecline`

Condition commands: `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the UAFS Resolution"** (`UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolution`)
  - Leads to: [UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro](UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFDefaultAlexandraPersephoneStartOption highlight
```
