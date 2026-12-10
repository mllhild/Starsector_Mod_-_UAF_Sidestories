# UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionECont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 267 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionECont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionECont`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionE](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionE.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionECont
```

Variables / flags checked: `$option`

## Text shown

> As your crew sorts through the aftermath of the situation, you report the incident back to the relevant authorities. If you had made different choices perhaps you would not have such a regrettable ending.

## Images shown

- Illustration `free_orbit` (vanilla/other illustration id)

## Player options

- **"Continue"** (`UAFTiltedDaggerPartTwo_YimiePostRescueOperationLeaveYimieBeConfrontOptionEEnd`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt.md)
  - Availability: always shown

## Full script

```
ShowImageVisual free_orbit
```
