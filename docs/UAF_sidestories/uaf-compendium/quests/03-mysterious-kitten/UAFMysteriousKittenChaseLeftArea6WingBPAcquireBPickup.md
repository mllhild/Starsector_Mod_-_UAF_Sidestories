# UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 533 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemBPickup`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireB](UAFMysteriousKittenChaseLeftArea6WingBPAcquireB.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemBPickup
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFCatMinigameWingBPAcquire = true
```

## Text shown

> A few minutes later, they successfully gain access and extract the protected file. "It's done! We've got it, captain!" You thank the specialist and end the call.

## Images shown

_No image change._

## Player options

- **"Go back"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md)
  - Availability: always shown

## Full script

```
UAFCatMiniGameBPGacha gachaB
$player.UAFCatMinigameWingBPAcquire = true
```
