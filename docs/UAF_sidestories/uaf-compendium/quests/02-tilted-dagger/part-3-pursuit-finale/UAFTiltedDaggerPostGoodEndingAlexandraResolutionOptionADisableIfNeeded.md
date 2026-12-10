# UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 461 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded`

## How it starts / trigger

- **Trigger:** `UAFTiltedDaggerPostGoodEndingAlexandraOptionADisableIfNeeded`
- **Reached from:**
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro](UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro.md) (script: "FireBest UAFTiltedDaggerPostGoodEndingAlexandraOptionADisableIfNeeded")

## Conditions and variables checked

```
$player.credits < 200000
```

Variables / flags checked: `$player.credits`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptA "You need 200,000 credits."
SetTooltipHighlightColors UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptA highlights
SetTooltipHighlights UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptA 200,000
SetEnabled UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptA false
```
