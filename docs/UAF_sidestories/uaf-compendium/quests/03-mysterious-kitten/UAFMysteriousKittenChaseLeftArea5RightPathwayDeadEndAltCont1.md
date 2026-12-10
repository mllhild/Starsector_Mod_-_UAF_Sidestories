# UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 521 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont.md) (option: ""Huh? What!?"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFCatMinigameWingPerseEncounter = true
```

## Text shown

> "It is theorized that it takes 28 stab wounds to kill someone in record time. Would you like to find out?"
>
> After hearing such words, your brain seems to ignite itself, expanding beyond its limit to deal with the strange woman. Without wasting a single second, your body is already sprinting away before you realize it.

## Images shown

_No image change._

## Player options

- **"Run and don't look back"** (`UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "28 stab wounds"
$player.UAFCatMinigameWingPerseEncounter = true
```
