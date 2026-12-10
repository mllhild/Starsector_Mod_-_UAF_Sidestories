# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont2

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 583 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont2`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont1](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont1.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont2
```

Variables / flags checked: `$option`

## Text shown

> The lights automatically light up one by one as you walk through the corridors. The interior of the hangar is surprisingly more well-maintained than the entrance.
>
> As you step further, you can now see the strikecraft deep in its slumber at the center of the hangar. Nia stops in her tracks and makes a welcoming gesture. "Captain $playerName, welcome to the project site of the Lynx."

## Images shown

_No image change._

## Player options

- **""The Lynx? What happened here?""** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont3`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont3](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont3.md)
  - Availability: always shown

## Full script

```
(empty)
```
