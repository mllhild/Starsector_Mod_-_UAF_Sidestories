# UAFMysteriousKittenChaseEndStartBuildingNiaAskContEnd

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 594 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskContEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyContEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyContEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
DismissDialog
```
