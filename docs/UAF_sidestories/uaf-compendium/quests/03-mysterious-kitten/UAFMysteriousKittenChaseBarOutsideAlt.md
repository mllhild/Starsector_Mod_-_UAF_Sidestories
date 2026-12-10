# UAFMysteriousKittenChaseBarOutsideAlt

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 500 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseBarOutsideAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseCont`.
- **Reached from:**
  - [UAFMysteriousKittenChaseOutside](UAFMysteriousKittenChaseOutside.md) (option: "Chase the kitten")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseCont
$player.uaf_cat_first_encounter_start
```

Variables / flags checked: `$option`, `$player.uaf_cat_first_encounter_start`

## Text shown

> You returned to the back alley and the cat is nowhere to be seen.

Extra text added by script:

```
AddTextSmall "You need to find the cat!" gray
```

## Images shown

- Illustration `uaf_cat_encounter_start_alt` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_start_alt.png`

## Player options

- **"Continue chasing the kitten"** (`UAFMysteriousKittenChaseContinue`)
  - Leads to: [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md)
  - Availability: always shown
- **"Go back"** (`UAFMysteriousKittenChaseBeginBack`)
  - Leads to: [UAFMysteriousKittenChaseBack](UAFMysteriousKittenChaseBack.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_start_alt
#UAFScenePlayBGM uaf_cat_chase_minigame_test
AddTextSmall "You need to find the cat!" gray
```
