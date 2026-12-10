# UAFTiltedDaggerPartOneYimieOptionB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 49 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieOptionB`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieIntroductionDecide](UAFTiltedDaggerPartOneYimieIntroductionDecide.md) (option: "Say you can look into it")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieOptionB
```

Variables / flags checked: `$option`

## Text shown

> You react quickly, tying her hair and taking her glasses. The two of you head for a side exit out of the bar, using others to block the MPs’ view. Far enough away, you offer to look into the matter together. Bitter determination fills her voice, "Someone has to stay behind to keep an eye out for the stolen data. Between the two of us, I’m the better fit looking for it." She puts her hand out...

## Images shown

_No image change._

## Player options

- **"Shake her hand"** (`UAFTiltedDaggerPartOne_YimieOptionB_Shakehand`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionBShakehand](UAFTiltedDaggerPartOneYimieOptionBShakehand.md)
  - Availability: always shown
- **"Politely refuse"** (`UAFTiltedDaggerPartOne_YimieOptionB_Refuse`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionBRefuse](UAFTiltedDaggerPartOneYimieOptionBRefuse.md)
  - Availability: always shown

## Full script

```
(empty)
```
