# UAFTiltedDaggerPartThreeLanunRaidCommencedStart

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 372 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommenced`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommenced](UAFTiltedDaggerPartThreeLanunRaidCommenced.md) (option: ""Look out!"")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommenced
```

Variables / flags checked: `$option`

## Text shown

> Yimie cries out from beside the craft. Turning, you see that she’s scrambling towards you as gunfire rings out from the far side of the hangar. You, Mizuki, and your security team spring into action. For several minutes you trade fire with what seems to be an endless amount of Pathers.
>
> At some point you stopped keeping count of how many you've gunned down, moving from one to the next. Thankfully, you and your team get the upper hand and begin to advance on the enemy. Sensing the shift in the battle, the enemy makes a break for the last remaining frigate on the station. As it takes off, your ships open fire on it. A lucky shot clips the engine, yet it manages to take cover in the nearby asteroid belt. It won't be long before it escapes.

## Images shown

- Illustration `raid_valuables_result` (vanilla/other illustration id)

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCommencedCont`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedCont](UAFTiltedDaggerPartThreeLanunRaidCommencedCont.md)
  - Availability: always shown

## Full script

```
ShowImageVisual raid_valuables_result
```
