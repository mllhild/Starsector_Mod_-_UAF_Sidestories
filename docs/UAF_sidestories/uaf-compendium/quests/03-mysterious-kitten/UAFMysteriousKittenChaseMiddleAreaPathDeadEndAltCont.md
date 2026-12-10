# UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 545 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont`.
- **Reached from:**
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt.md) (option: ""Who are you? Why do you know my name!?"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont
```

Variables / flags checked: `$option`

## Text shown

> She continues walking towards you and stops. The strange woman holds a... notebook? Wait, it's more like a dossier.
>
> "According to this file, y-you are Subject Number: 621." At first glance, she seems harmless. Yet, there's an unusual air about her and her sudden appearance.

## Images shown

- Conversation with (portrait) `uaf_admin_sophia`

## Player options

- **""Subject? 621? Huh?""** (`UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont1`)
  - Leads to: [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont1](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont1.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_admin_sophia true true
```
