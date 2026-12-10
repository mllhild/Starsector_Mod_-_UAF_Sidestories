# UAFMysteriousKittenChaseContinue

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 501 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseContinue`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseContinue`.
- **Reached from:**
  - [UAFMysteriousKittenChaseBarOutside](UAFMysteriousKittenChaseBarOutside.md) (option: "Continue chasing the kitten")
  - [UAFMysteriousKittenChaseBarOutsideAlt](UAFMysteriousKittenChaseBarOutsideAlt.md) (option: "Continue chasing the kitten")
  - [UAFMysteriousKittenChaseLeftArea](UAFMysteriousKittenChaseLeftArea.md) (option: "Downward path (Return to start)")
  - [UAFMysteriousKittenChaseMiddleAreaPath](UAFMysteriousKittenChaseMiddleAreaPath.md) (option: "Move downward (Return to start)")
  - [UAFMysteriousKittenChaseRightAreaStart](UAFMysteriousKittenChaseRightAreaStart.md) (option: "Downward path (Return to start)")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseContinue
```

Variables / flags checked: `$option`

## Text shown

> You lost sight of the kitten. There are three paths before you.
>
> Which way you will go?

## Images shown

- Illustration `uaf_cat_encounter_fork_begin` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_fork_begin.png`

## Player options

- **"Left Path"** (`UAFMysteriousKittenChaseBeginLeft`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea](UAFMysteriousKittenChaseLeftArea.md)
  - Availability: always shown
- **"Middle Path"** (`UAFMysteriousKittenChaseBeginMid`)
  - Leads to: [UAFMysteriousKittenChaseMiddleAreaPath](UAFMysteriousKittenChaseMiddleAreaPath.md)
  - Availability: always shown
- **"Right Path"** (`UAFMysteriousKittenChaseBeginRightAreaA`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStart](UAFMysteriousKittenChaseRightAreaStart.md)
  - Availability: always shown
- **"Back"** (`UAFMysteriousKittenChaseBeginBack`)
  - Leads to: [UAFMysteriousKittenChaseBack](UAFMysteriousKittenChaseBack.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_fork_begin
SetShortcut UAFMysteriousKittenChaseBeginLeft "A" true
SetShortcut UAFMysteriousKittenChaseBeginMid "W" true
SetShortcut UAFMysteriousKittenChaseBeginRightAreaA "D" true
SetShortcut UAFMysteriousKittenChaseBeginBack "S" true
#SetShortcut sampleMoveUp "VK_KP_UP" VK_UP
#SetShortcut sampleMoveDown "VK_KP_DOWN" VK_DOWN
#SetShortcut sampleMoveLeft "VK_KP_LEFT" VK_LEFT
#SetShortcut sampleMoveRight "VK_KP_RIGHT" VK_RIGHT
```
