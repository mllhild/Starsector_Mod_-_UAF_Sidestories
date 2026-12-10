# UAFMysteriousKittenChaseLeftArea6WingBPAcquireA

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 530 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea6WingBPAcquireA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemA`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea6](UAFMysteriousKittenChaseLeftArea6.md) (option: "Investigate the pile of rubbish")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFCatMinigameWingBPAcquire = true
```

## Text shown

> Curious, you rummage through the pile only to discover that there is a functional blueprint of some sort.
>
> It's unusual to see something important lying alongside the trash. Someone must have overlooked and threw it here. Whatever the reason, the blueprint is now yours.

## Images shown

_No image change._

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md)
  - Availability: always shown

## Full script

```
UAFCatMiniGameBPGacha gachaA
$player.UAFCatMinigameWingBPAcquire = true
```
