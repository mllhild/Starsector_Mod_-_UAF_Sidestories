# UAFMysteriousKittenChaseBack

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 502 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseBack`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseBeginBack`.
- **Reached from:**
  - [UAFMysteriousKittenChaseBarOutside](UAFMysteriousKittenChaseBarOutside.md) (option: "Go back")
  - [UAFMysteriousKittenChaseBarOutsideAlt](UAFMysteriousKittenChaseBarOutsideAlt.md) (option: "Go back")
  - [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md) (option: "Back")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseBeginBack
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
