# UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 548 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3`.
- **Reached from:**
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont2](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont2.md) (option: "Run and don't look back")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFCatMinigameWingSophiaEncounter = true
```

## Text shown

> Only a fool would not take this opportunity to escape from such a dangerous person. Without further deliberation, you sprint away like a deer running for its life.
>
> Whoever that Sophia was, she's a hazard to your health no matter how you look at it.

Extra text added by script:

```
AddTextSmall "You have escaped death." good
```

## Images shown

_No image change._

## Player options

- **"Keep running"** (`UAFMysteriousKittenChaseBeginMid`)
  - Leads to: [UAFMysteriousKittenChaseMiddleAreaPath](UAFMysteriousKittenChaseMiddleAreaPath.md)
  - Availability: always shown

## Full script

```
$player.UAFCatMinigameWingSophiaEncounter = true
AddTextSmall "You have escaped death." good
```
