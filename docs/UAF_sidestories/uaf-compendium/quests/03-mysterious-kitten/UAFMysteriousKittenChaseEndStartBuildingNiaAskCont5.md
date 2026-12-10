# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont5

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 586 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont5`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont5`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont4](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont4.md) (option: "Open the file")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont5
```

Variables / flags checked: `$option`

## Text shown

> "Her modular weapon systems are already functional except for the subsystems." Nia ponders deeply about something.
>
> "Maybe this is a terrible decision but perhaps… meeting you here is more than just coincidence. Knowing your skills, and your track record for fortune, I think you can help me finish what I have set out to do."

## Images shown

_No image change._

## Player options

- **""Okay then, what can I do to help?""** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont6`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6.md)
  - Availability: always shown

## Full script

```
UAFReputationRewards SHOW_SHIP
```
