# UAFTiltedDaggerPartOneNurMizukiLanding

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 137 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneNurMizukiLanding`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_nur_station_market
$global.UAFTiltedDaggerPartOneWreckageInteraction score:1000
!$global.UAFTiltedDaggerPartOneNurMizukiLeaving
```

Variables / flags checked: `$global.UAFTiltedDaggerPartOneNurMizukiLeaving`, `$global.UAFTiltedDaggerPartOneWreckageInteraction`, `$market.id`

## Text shown

> Upon arrival at the space port, Mizuki turns to you. "We need to come up with a plan of action. I'm going to ask around about where Yimie is being held. Meet me at the bar when you're ready. And don't take too long, the clock is ticking on this one."

## Images shown

- Portrait of `uaf_mizuki`

## Player options

_No options of its own._

Also runs: `FireAll UAFTiltedDaggerPartOneNurLandingMizukiMainOptions` → [UAFTiltedDaggerPartOneNurMizukiLandingOption1](UAFTiltedDaggerPartOneNurMizukiLandingOption1.md), [UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable](UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable.md), [UAFTiltedDaggerPartOneNurMizukiLandingOption2](UAFTiltedDaggerPartOneNurMizukiLandingOption2.md)

## Full script

```
ShowPersonVisual true uaf_mizuki
SetTextHighlights "Meet me at the bar"
FireAll UAFTiltedDaggerPartOneNurLandingMizukiMainOptions
```
