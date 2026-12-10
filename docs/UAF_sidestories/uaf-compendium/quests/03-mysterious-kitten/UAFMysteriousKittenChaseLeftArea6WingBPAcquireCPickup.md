# UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 536 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemCPickup`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireC](UAFMysteriousKittenChaseLeftArea6WingBPAcquireC.md) (option: "Take a closer look and pick it up")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemCPickup
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFCatMinigameWingBPAcquireLynxBP = true
$player.UAFCatMinigameWingBPAcquire = true
```

## Text shown

> You pick up the object and give it a thorough inspection. It turns out to be a blueprint of a fighter, however, the data seems incomplete. Perhaps studying it more closely later might lead to more clues.
>
> For now, you resume the hunt.

## Images shown

_No image change._

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md)
  - Availability: always shown

## Full script

```
UAFCatMiniGameBPGacha gachaC
$player.UAFCatMinigameWingBPAcquireLynxBP = true
$player.UAFCatMinigameWingBPAcquire = true
```
