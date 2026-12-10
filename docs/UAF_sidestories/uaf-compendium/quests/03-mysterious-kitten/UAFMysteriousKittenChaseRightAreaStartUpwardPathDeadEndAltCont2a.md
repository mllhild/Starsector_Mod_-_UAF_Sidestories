# UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 558 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1.md) (option: ""Yes, I did saw it and I am loving every part of it!"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFCatMinigameWingSolvEncounter = true
```

## Text shown

> "You... bastard! That's it!" She quickly pulls out a pistol from her coat and aims it at you with immense rage.
>
> You know exactly what is going to happen. You use eighty percent of your brain computing power and calculate the possible trajectory and timing of when you will dodge the bullet.

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_uaf_gun_click`

## Player options

- **"Dodge and escape!"** (`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3.md)
  - Availability: always shown

## Full script

```
UAFModularSFXPlayer ui_uaf_gun_click
$player.UAFCatMinigameWingSolvEncounter = true
```
