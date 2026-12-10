# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 593 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont8`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7.md) (option: "Continue")
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont1](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont1.md) (option: ""Don't worry, I won't."")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont8
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.uaf_kitten_problem = true
```

## Text shown

> You chat with Nia for another hour, further discussing the Lynx as well as Nia's past history with it. After a while you give her your thanks before leaving. She remains to conduct several adjustments to its system. She assures you that the Lynx will be sent to your fleet in short order.

## Images shown

_No image change._

## Player options

- **"Leave"** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyContEnd`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskContEnd](UAFMysteriousKittenChaseEndStartBuildingNiaAskContEnd.md)
  - Availability: always shown

## Full script

```
AddShip $global.uafg_ship
UAFReputationRewards MEMORY_CLEANUP
$global.uaf_kitten_problem = true
Call $global.UAFProjectLynxMission updateStage
```
