# UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 556 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt.md) (option: "Turn around slowly")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont
```

Variables / flags checked: `$option`

## Text shown

> What you see is a woman in military uniform adorned with multitudes of medals. One glance and you can tell that she's a high ranking official in the Federation. For some reason, she's scowling at you.
>
> And then the woman speaks. "So, you saw it? I'm sure you did!"

## Images shown

- Conversation with (portrait) `uaf_capt_solvernia`

## Player options

- **""Huh?""** (`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_capt_solvernia true true
```
