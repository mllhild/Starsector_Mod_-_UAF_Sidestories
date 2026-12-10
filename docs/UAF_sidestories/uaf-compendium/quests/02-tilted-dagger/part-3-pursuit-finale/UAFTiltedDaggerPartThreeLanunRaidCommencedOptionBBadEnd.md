# UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadEnd

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 386 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedOptionBEnd`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont.md) (option: "Leave Lanun and return to Nur")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedOptionBEnd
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
