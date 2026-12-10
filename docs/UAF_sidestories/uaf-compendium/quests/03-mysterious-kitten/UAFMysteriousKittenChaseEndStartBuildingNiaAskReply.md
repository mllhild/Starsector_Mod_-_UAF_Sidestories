# UAFMysteriousKittenChaseEndStartBuildingNiaAskReply

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 581 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskReply`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReply`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAsk](UAFMysteriousKittenChaseEndStartBuildingNiaAsk.md) (option: ""I guess so... but what is this place?"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReply
```

Variables / flags checked: `$option`

## Text shown

> Nia looks up at the structure again and answers your question. "Hmm... I suppose you're trustworthy enough. Alright, I'll tell you."
>
> She pauses for a bit and then starts explaining, "It may look like your usual abandoned warehouse, but really, it's a hidden hangar for a strikecraft I made a long time ago."

## Images shown

_No image change._

## Player options

- **""A strikecraft?""** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont1`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont1](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont1.md)
  - Availability: always shown

## Full script

```
(empty)
```
