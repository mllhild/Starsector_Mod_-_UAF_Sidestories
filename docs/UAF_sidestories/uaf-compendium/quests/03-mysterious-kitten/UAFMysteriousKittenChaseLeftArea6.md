# UAFMysteriousKittenChaseLeftArea6

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 526 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea6`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathItem`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md) (option: "Left Path")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathItem
!$player.UAFCatMinigameWingBPAcquire
```

Variables / flags checked: `$option`, `$player.UAFCatMinigameWingBPAcquire`

## Text shown

> You find yourself at a dead end. However, you see a pile of electronics. Looking at it, you feel that there's more to it.
>
> You also realize that this spot is good to lure out the kitten by placing a can of tuna on the ground.

## Images shown

- Illustration `uaf_cat_encounter_route_c_deadend_top_left_deadend` → `graphics/illustrations/cat_encounter/uaf_cat_encounter_route_c_deadend_top_left_deadend.png`

## Player options

- **"Investigate the pile of rubbish"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemA`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea6WingBPAcquireA](UAFMysteriousKittenChaseLeftArea6WingBPAcquireA.md)
  - Availability: always shown
- **"Contact somebody for help (Consumes 2 SP)"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemB`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea6WingBPAcquireB](UAFMysteriousKittenChaseLeftArea6WingBPAcquireB.md)
  - Availability:
    - set disabled by [UAFCatMinigameBPDisableifNeeded2SP](UAFCatMinigameBPDisableifNeeded2SP.md) when `!UAFPlayerFleet checkStoryPoint 2`
    - tooltip: "Not enough story points. (Consumes 2 Story Points)"
- **"Open a can of seafood paste and hope to lure it out (Consumes 3 SP)"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemC`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea6WingBPAcquireC](UAFMysteriousKittenChaseLeftArea6WingBPAcquireC.md)
  - Availability:
    - set disabled by [UAFCatMinigameBPDisableifNeeded3SP](UAFCatMinigameBPDisableifNeeded3SP.md) when `!UAFPlayerFleet checkStoryPoint 3`
    - tooltip: "Not enough story points. (Consumes 3 Story Points)"
- **"Go back"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md)
  - Availability: always shown

Also runs: `FireBest UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemB`, `FireBest UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemC`

## Full script

```
ShowImageVisual uaf_cat_encounter_route_c_deadend_top_left_deadend
UAFCatMiniGameBPGacha setConfirmationOptionCatMiniGameBPSP
FireBest UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemB
FireBest UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemC
SetOptionColor UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemB "159,233,125,255"
SetOptionColor UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemC "159,233,125,255"
```
