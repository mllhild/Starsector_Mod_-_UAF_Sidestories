# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 262 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionDCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionD](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionD.md) (option: ""Don't do this."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionDCont
```

Variables / flags checked: `$option`

## Text shown

> "Don't do anything you’ll regret." Mizuki says, hands held high.
>
> "I won’t." She says as the bullet leaves the barrel.
>
> In a handful of seconds, Yimie is gunned down by your troops. Her and Mizuki’s corpses lie bloody on the floor of the bridge. It doesn't take long for her body to be collected. In fifteen minutes, your bridge is already scrubbed clean. The medical team surveys what few scratches the incident marked on your personnel. However, you and the crew carry on. An unfortunate, if not regrettable, end to the affair.

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_uaf_gun_shot`

## Player options

- **""...""** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionDEnd`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt.md)
  - Availability: always shown

## Full script

```
UAFModularSFXPlayer ui_uaf_gun_shot
```
