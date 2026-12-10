# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont1

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 582 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont1`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskReply](UAFMysteriousKittenChaseEndStartBuildingNiaAskReply.md) (option: ""A strikecraft?"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont1
```

Variables / flags checked: `$option`

## Text shown

> "Yes, a strikecraft. It would be better if you see it for yourself. Come with me." You follow Nia towards the entrance of the hangar.
>
> She approaches the access panel for the smaller man-sized entrance and proceeds with giving her biometrics. Once the access verification is done, she prompts you to get inside of the facility.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont2`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont2](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont2.md)
  - Availability: always shown

## Full script

```
(empty)
```
