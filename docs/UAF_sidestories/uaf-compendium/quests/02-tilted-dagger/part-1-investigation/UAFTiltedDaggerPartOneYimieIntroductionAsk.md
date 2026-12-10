# UAFTiltedDaggerPartOneYimieIntroductionAsk

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 43 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieIntroductionAsk`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieIntroductionAsk`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieIntroduction](UAFTiltedDaggerPartOneYimieIntroduction.md) (option: "Ask what happened")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieIntroductionAsk
```

Variables / flags checked: `$option`

## Text shown

> After giving your name, you ask about her situation. "We had our suspicions when we left port." She says rapidly as she crosses her arms. "Things on inventory were mismatched. Parts and tools going missing. Radars picking up false positives. Marks of sabotage. It was obvious, but Command wanted flight data for a new fighter craft, and we were already under a lot of stress from all these problems stacking up." She shakes her head. 
>
> "I can’t believe she would do something like this." She looks you dead in the eye, her expression darkening. "I think the saboteur was Captain Mizuki, my direct superior and the Resolution’s Aviation Officer. Captain Mizuki was always very secretive. She would occasionally disappear for hours on end only to show up at the end of the day for inspection. On those occasions, something always went very wrong, and it always ended up grounding our test flights the following day."

## Images shown

_No image change._

## Player options

- **"Continue listening"** (`UAFTiltedDaggerPartOne_YimieIntroductionDecide`)
  - Leads to: [UAFTiltedDaggerPartOneYimieIntroductionDecide](UAFTiltedDaggerPartOneYimieIntroductionDecide.md)
  - Availability: always shown

## Full script

```
(empty)
```
