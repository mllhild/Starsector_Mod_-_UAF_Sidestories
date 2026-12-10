# UAFTiltedDaggerPartOneYimieIntroduction

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 42 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieIntroduction`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieIntroduction`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneOptionStart](UAFTiltedDaggerPartOneOptionStart.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieIntroduction
```

Variables / flags checked: `$option`

## Text shown

> After taking some twisting paths and going down a few levels, you let go. A deep sigh escapes her mouth. "Thanks," she mutters breathlessly. After taking a few minutes to calm down, the two of you find another private space to sit down and chat. The more anonymity, the better off you'll be. 
>
> "Yimie Thompson, commanding officer of the 5th Experimental Flight Wing on the Resolution. Or, at least I was." She says hurryingly. Her eyes shift rapidly between you and the entrance. "We were ambushed near Entiaris and they managed to disable the ship. No long-distance comms, so I had to fly here on my own to get help. And when I got here, well…" Her eyes impulsively scan the bar area. Though the two of you are now on a different floor, Yimie is still on high alert.

## Images shown

_No image change._

## Player options

- **"Ask what happened"** (`UAFTiltedDaggerPartOne_YimieIntroductionAsk`)
  - Leads to: [UAFTiltedDaggerPartOneYimieIntroductionAsk](UAFTiltedDaggerPartOneYimieIntroductionAsk.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Yimie Thompson"
```
