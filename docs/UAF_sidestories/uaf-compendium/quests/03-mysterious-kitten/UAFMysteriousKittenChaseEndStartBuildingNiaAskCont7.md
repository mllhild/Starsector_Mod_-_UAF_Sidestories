# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 588 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont7`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6.md) (option: ""Understood, I can pretty much do that."")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont7
!$player.UAFCatMinigameWingBPAcquireLynxBP
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingBPAcquireLynxBP`

## Text shown

> "Wonderful! I'll make the arrangements so she can join your fleet. It won't take long. Captain—" Nia steps closer to you and extends her right hand. "You have my gratitude, captain. Because of this, she can take flight in the cosmos once more."
>
> You shake hands with her. Nia's smile reaches her eyes. You enter the Lynx's cockpit while she leans over the side explaining its Automata-hybrid classification. It can be converted to a non-automated ship through a certain method.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont8`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8.md)
  - Availability: always shown

## Full script

```
(empty)
```
