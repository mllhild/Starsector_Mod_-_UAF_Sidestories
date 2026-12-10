# UAFMysteriousKittenChaseEndStartBuildingNiaAskCont4

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 585 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNiaAskCont4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont4`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont3](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont3.md) (option: ""That sounds troublesome."")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont4
```

Variables / flags checked: `$option`

## Text shown

> Nia sighs bitterly. "Indeed. Her weapon systems are complete, but her most crucial part is yet to be finished. The multi-combat subsystem." She looks at you with her usual smile. Her eyes seem to go through a series of emotions, curiosity, wariness, reluctance.
>
> "I'll send you her documentation." she says as if surrendering. Nia taps her TriPad and sends you the specification of the Lynx.

## Images shown

_No image change._

## Player options

- **"Open the file"** (`UAFMysteriousKittenStrangeBuildingNiaMeetReplyCont5`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont5](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont5.md)
  - Availability: always shown

## Full script

```
UAFReputationRewards START_QUEST uaf_wing_lynx_ahft "UAFS Yousei" 0
```
