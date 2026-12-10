# UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 520 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt.md) (option: ""!!!"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont
```

Variables / flags checked: `$option`

## Text shown

> Standing before you is a sharply dressed woman in military garb. Her lavender hair 
>
> Her words bring a chill to your spine. "Hello, $playerName. How fast can you run?"

## Images shown

- Conversation with (portrait) `uaf_capt_persephone`

## Player options

- **""Huh? What!?""** (`UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_capt_persephone true true
```
