# UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 203 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedA`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPartTwoNurRaidFinishedA`
- Fired by the game or the mod's Java code whenever `UAFTiltedDaggerPartTwoNurRaidFinishedA` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

Variables / flags set:

```
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued = true
```

## Text shown

> Yimie Thompson has been extracted. Unfortunately, it's impossible to keep an operation of this size under wraps for long, and rumors and accusations will start flying against you in no time. You’ll have to lay low for a while until the heat dies down.
>
> With Yimie now in your custody, you rendezvous with Mizuki aboard your flagship.

Extra text added by script:

```
AddTextSmall "Nearby United Auroran Federation patrol fleets will start chasing you. Avoid them at all cost." bad
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued = true
Call $global.UAFTiltedDaggerMission updateStage
AddTextSmall "Nearby United Auroran Federation patrol fleets will start chasing you. Avoid them at all cost." bad
```
