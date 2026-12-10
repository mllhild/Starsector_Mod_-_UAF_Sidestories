# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEnding

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 589 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEnding`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont7`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6.md) (option: ""Understood, I can pretty much do that."")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont7
$player.UAFCatMinigameWingBPAcquireLynxBP
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingBPAcquireLynxBP`

## Text shown

> "Wonderful! I'll make the arrangements so she can join your fleet. It won't take long. Captain—" Nia steps closer to you and extends her right hand. "You have my gratitude, captain. Because of this, she can take flight in the cosmos once more."
>
> You shake hands with her. Nia's smile reaches her eyes. You enter the Lynx's cockpit while she leans over the side explaining its Automata-hybrid classification. When she moves to the technicalities, you remember the blueprint you picked up. Now might be the time to bring this up to Nia.

## Images shown

_No image change._

## Player options

- **"Tell Nia about the strange blueprint"** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont7ALTEndingCont`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
