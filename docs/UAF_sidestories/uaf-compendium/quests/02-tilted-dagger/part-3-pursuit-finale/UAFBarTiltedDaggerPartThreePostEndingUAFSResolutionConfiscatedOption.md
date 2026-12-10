# UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 468 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThreePostEndingResolutionConfiscated_Option`.
- **Reached from:**
  - [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedInitialize](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedInitialize.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThreePostEndingResolutionConfiscated_Option
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPostEndingAlexandraReprimandPlayer = true
```

## Text shown

> "Tut, tut, such a mischievous starfarer. Such a clumsy attempt at acquiring a high-end military asset. A ship goes missing, lost in the void of space, feared destroyed, and yet you dare to bring it to my station without a word of explanation?" The administrator's voice is soft and polite as she scolds you. You see her take off her glove and your face is stinging before you can register what happened.
>
> Alexandra let's out an exasperated sigh. "If I may request one thing... be craftier than that. I managed to ease some tensions by seizing the ship and processing it by the book, convincing all relevant parties that you had willingly surrendered it for official investigation. Bless your kindhearted soul. But repeat this kind of carelessness again and I will not save you. Now, if you have learned your lesson, do enjoy your stay. Good day."

## Images shown

_No image change._

## Player options

- **"Be on your way"** (`UAFTiltedDaggerPartThreePostEndingResolutionConfiscatedSceneEnd`)
  - Leads to: [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedEnd](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedEnd.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "by seizing the ship and processing it by the book"
$global.UAFTiltedDaggerPostEndingAlexandraReprimandPlayer = true
AdjustRepPerson uaf_alexandra HOSTILE -10
```
