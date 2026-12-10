# UAFTiltedDaggerPartThreeLanunRaidCommenced

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 371 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommenced`

## How it starts / trigger

- **Trigger:** `MarketPostDock`
- Fired by the game or the mod's Java code whenever `MarketPostDock` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_lanun_station_market
$global.UAFTiltedDaggerPartThree_LanunPostDialog
!$global.UAFTiltedDaggerPartThree_LanunPostOperation
```

Variables / flags checked: `$global.UAFTiltedDaggerPartThree_LanunPostDialog`, `$global.UAFTiltedDaggerPartThree_LanunPostOperation`, `$market.id`

## Text shown

> You head toward Lanun’s docking area, and after navigating towards the appropriate areas, find Mizuki watching Yimie crawl over a strike craft parked in a newly unsealed fighter bay. "Hey!" Mizuki calls out to you with a bit of pride. "You’re finally here! We got here just in time, too. It looks like they were packing up the Hyper Aria prototype when they learned we were onto them. Yimie’s giving her a once over before we retrieve her to make sure nothing is missing. In the meantime, we better do a sweep before we leave. You may have put the fleet out of action, but there could still-"

## Images shown

- Portrait of `uaf_mizuki`

## Player options

- **""Look out!""** (`UAFTiltedDaggerPartThree_LanunRaidCommenced`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedStart](UAFTiltedDaggerPartThreeLanunRaidCommencedStart.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_mizuki
#FireAll UAFTiltedDaggerPartThreeLanunPatherEncounter
```
