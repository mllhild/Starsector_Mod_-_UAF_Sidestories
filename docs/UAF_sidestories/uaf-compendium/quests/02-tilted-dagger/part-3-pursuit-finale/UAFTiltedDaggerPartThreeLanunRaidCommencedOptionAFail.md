# UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 380 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedOptionACont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA.md) (option: ""I do."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedOptionACont
UAFRelationCheck "<" 10
```

Variables / flags checked: `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$global.UAFTiltedDaggerPartThree_FailureConclusion = true
```

## Text shown

> "Then you know I can't follow that order."
>
> The jet whines to life before roaring to chase after the fleeing Pathers. You go on your comms urgently seeking another transport for Mizuki. It isn't long before you hear reports of Yimie hosing the frigate with tracer-fire. The medic shakes his head at you. Mizuki does not survive the hour, and you close her eyes just after her vitals cease. Yimie reports success, with some triumph in her voice. You feel little of it while your hands are still slick with Mizuki's blood.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionFailure`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "155,0,0,255"
SetTextHighlights "Mizuki does not survive the hour"
$global.UAFTiltedDaggerPartThree_FailureConclusion = true
```
