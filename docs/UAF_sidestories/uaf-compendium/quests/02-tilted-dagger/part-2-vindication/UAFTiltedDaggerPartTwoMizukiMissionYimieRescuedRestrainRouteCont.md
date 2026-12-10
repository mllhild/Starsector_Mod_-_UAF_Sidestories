# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 239 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimieCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRoute](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRoute.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimieCont
```

Variables / flags checked: `$option`

## Text shown

> Yimie enters the bridge, displeased. "And here I thought you trusted me, $playerName?!" She spots Mizuki beside you and becomes enraged. Your guards restrain her as she struggles, trying to reach Mizuki.
>
> "Your thieving friends cut you loose? Didn't get your big payday!? Didn't enjoy hanging out in their goddamned filthy rust-buckets!? Huh!?" She speaks venomously, kicking and screaming, managing to cause a guard to fall down with her to the floor. Yimie groans in pain. The other guards rush to secure her.

## Images shown

_No image change._

## Player options

- **"Try to calm her down"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationRestrainYimieCont1`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont1.md)
  - Availability: always shown

## Full script

```
(empty)
```
