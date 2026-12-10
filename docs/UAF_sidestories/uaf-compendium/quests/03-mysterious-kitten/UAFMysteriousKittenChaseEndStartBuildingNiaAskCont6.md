# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 587 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont6`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont5](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont5.md) (option: ""Okay then, what can I do to help?"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont6
```

Variables / flags checked: `$option`

## Text shown

> "I'm so glad that you are willing to help. Well then, what you must do is quite simple. You just need to take her with you. Make her a part of your fleet and deploy her in combat."
>
> "I will install a program that will record all of its real-time combat data, and will automatically transmit the data to me directly."

## Images shown

- Conversation with (portrait) `uaf_niaauroria`

## Player options

- **""Understood, I can pretty much do that.""** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont7`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7.md), [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEnding](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEnding.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_niaauroria true true
```
