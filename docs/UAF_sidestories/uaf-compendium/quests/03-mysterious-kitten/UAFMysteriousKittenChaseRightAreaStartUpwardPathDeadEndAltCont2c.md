# UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 560 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1.md) (option: ""Ligma."")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFCatMinigameWingSolvEncounter = true
```

## Text shown

> "Ligma what? I have enough of your nonsense!" She quickly pulls out a pistol from her coat and aims it at you with immense rage.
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
