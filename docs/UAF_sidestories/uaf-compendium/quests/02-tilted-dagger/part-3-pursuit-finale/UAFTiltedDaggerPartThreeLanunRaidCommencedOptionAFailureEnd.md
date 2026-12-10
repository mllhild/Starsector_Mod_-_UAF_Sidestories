# UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailureEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 382 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailureEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionFailureEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont.md) (option: "Leave Lanun and return to Nur")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionFailureEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
DismissDialog
```
