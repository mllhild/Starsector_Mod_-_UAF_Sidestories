# UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 522 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1.md) (option: "Run and don't look back")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2
```

Variables / flags checked: `$option`

## Text shown

> With all of your might and heightened sense of self-preservation, you run away from her without a single glance back.

Extra text added by script:

```
AddTextSmall "You have escaped death." good
```

## Images shown

_No image change._

## Player options

- **"Keep running"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaRightPath`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea5RightPathway](UAFMysteriousKittenChaseLeftArea5RightPathway.md)
  - Availability: always shown

## Full script

```
AddTextSmall "You have escaped death." good
```
