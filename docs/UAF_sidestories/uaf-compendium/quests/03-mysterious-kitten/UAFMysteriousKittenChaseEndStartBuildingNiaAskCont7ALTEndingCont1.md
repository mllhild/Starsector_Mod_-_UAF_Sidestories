# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont1

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 591 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont7ALTEndingCont1`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont.md) (option: ""Very generous of you. I'll take good care of it."")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont7ALTEndingCont1
```

Variables / flags checked: `$option`

## Text shown

> "Indeed, you will. The Lynx is important to me so do your best. Additionally, the file transfer will be done soon." It takes her a couple of minutes to finish the process. Nia unplugs the blueprint and then she hands it back to you.
>
> "Do not get any strange ideas of selling this to the pirates or anywhere else. I'll be quite upset if you do." She flashes her most dangerous smile, and you feel a chill crawl up your spine.

## Images shown

_No image change._

## Player options

- **""Don't worry, I won't.""** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont8`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8.md)
  - Availability: always shown

## Full script

```
UAFCatMiniGameBPGacha gachaCNiaComplete
```
