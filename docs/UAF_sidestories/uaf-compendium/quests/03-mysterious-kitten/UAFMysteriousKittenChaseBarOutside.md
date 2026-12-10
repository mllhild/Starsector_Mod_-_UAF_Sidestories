# UAFMysteriousKittenChaseBarOutside

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 499 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseBarOutside`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseCont`.
- **Reached from:**
  - [UAFMysteriousKittenChaseOutside](UAFMysteriousKittenChaseOutside.md) (option: "Chase the kitten")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseCont
!$player.uaf_cat_first_encounter_start
```

Variables / flags checked: `$option`, `$player.uaf_cat_first_encounter_start`

Variables / flags set:

```
$player.uaf_cat_first_encounter_start = true
```

## Text shown

> With your nimbleness, you catch up to the kitten. However, it's not giving you any time to allow itself to be captured.
>
> Before you can take another step towards the elusive critter, you notice that it has led you to a back alley devoid of human traffic. You carefully decide on what you're about to do next.

Extra text added by script:

```
AddTextSmall "You might find something interesting along the way." gray
```

## Images shown

- Illustration `uaf_cat_encounter_start` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_start.png`

## Player options

- **"Continue chasing the kitten"** (`UAFMysteriousKittenChaseContinue`)
  - Leads to: [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md)
  - Availability: always shown
- **"Go back"** (`UAFMysteriousKittenChaseBeginBack`)
  - Leads to: [UAFMysteriousKittenChaseBack](UAFMysteriousKittenChaseBack.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_cat_encounter_start
#UAFScenePlayBGM uaf_cat_chase_minigame_test
AddTextSmall "You might find something interesting along the way." gray
$player.uaf_cat_first_encounter_start = true
```
