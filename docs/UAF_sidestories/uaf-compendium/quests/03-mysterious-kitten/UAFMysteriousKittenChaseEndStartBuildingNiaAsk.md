# UAFMysteriousKittenChaseEndStartBuildingNiaAsk

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 580 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAsk`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetAnswer`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNia](UAFMysteriousKittenChaseEndStartBuildingNia.md) (option: "Explain that you are chasing a kitten")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetAnswer
```

Variables / flags checked: `$option`

## Text shown

> Nia Aurora smiles, amused at the idea of you ending up here because of a kitten. "My, that's very dedicated of you. You really played with Kaavi."
>
> You give Nia a puzzled look. She bends down to pet the white and grey cat. Kaavi nuzzles against her hand. Nia's smile looks so soft. "Such a mischievous child. He likes to play games with people and you are just the latest victim."

## Images shown

_No image change._

## Player options

- **""I guess so... but what is this place?""** (`UAFMysteriousKittenStrangeBuildingNiaMeetReply`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskReply](UAFMysteriousKittenChaseEndStartBuildingNiaAskReply.md)
  - Availability: always shown

## Full script

```
(empty)
```
