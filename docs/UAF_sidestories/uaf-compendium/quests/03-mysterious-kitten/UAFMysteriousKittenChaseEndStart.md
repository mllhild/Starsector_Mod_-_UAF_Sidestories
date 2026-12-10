# UAFMysteriousKittenChaseEndStart

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 576 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseEnd`.
- **Reached from:**
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd.md) (option: "Attempt to catch it")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseEnd
```

Variables / flags checked: `$option`

## Text shown

> You carefully approach the kitten, you begin to tip-toe so as not to alert the little creature. After a few more steps, you prepare yourself to grab it.
>
> Until— "!!!" The kitten immediately turns to your direction. Startled, it lets out a cry and darts away from your grasp. You are exhausted. You contemplate what you are doing — you realize how ridiculous it is to be chasing a small kitten in a secluded area unknown to you.
>
> And then you look ahead. You see a massive steel door, wide enough to fit a small space shuttle into. It seems solid and looks recently cleaned, starkly contrasting with the worn surroundings.

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_uaf_cat_meow`

## Player options

- **"Walk up towards the structure"** (`UAFMysteriousKittenStrangeBuilding`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuilding](UAFMysteriousKittenChaseEndStartBuilding.md)
  - Availability: always shown

## Full script

```
UAFModularSFXPlayer ui_uaf_cat_meow
```
