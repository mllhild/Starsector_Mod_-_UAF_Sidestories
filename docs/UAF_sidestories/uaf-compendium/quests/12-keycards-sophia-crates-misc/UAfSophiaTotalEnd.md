# UAfSophiaTotalEnd

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1568 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAfSophiaTotalEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_return`.
- **Reached from:**
  - [UAfSophiaEndOfEncounter1](UAfSophiaEndOfEncounter1.md) (option: "The strange woman leaves. You decide to not pay it any mind and go about your business")
  - [UAfFSophiaAccept](UAfFSophiaAccept.md) (option: "Go back to bar")
  - [UAFSophiaDecline](UAFSophiaDecline.md) (option: "Go back to bar")

## Conditions and variables checked

```
$option == uaf_sophia_return
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `RestoreSavedVisual`

## Player options

_No options of its own._

## Full script

```
EndConversation DO_NOT_FIRE
RestoreSavedVisual
BarCMD showOptions
```
