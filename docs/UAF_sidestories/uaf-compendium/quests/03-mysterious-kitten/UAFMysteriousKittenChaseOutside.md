# UAFMysteriousKittenChaseOutside

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 498 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseOutside`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_station_vermilion_market
$player.uaf_seen_again
!$global.uaf_kitten_problem
```

Variables / flags checked: `$global.uaf_kitten_problem`, `$market.id`, `$player.uaf_seen_again`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Chase the kitten"** (`UAFMysteriousKittenChaseCont`)
  - Leads to: [UAFMysteriousKittenChaseBarOutside](UAFMysteriousKittenChaseBarOutside.md), [UAFMysteriousKittenChaseBarOutsideAlt](UAFMysteriousKittenChaseBarOutsideAlt.md)
  - Availability:
    - tooltip: "Chase the kitten."

## Full script

```
SetOptionColor UAFMysteriousKittenChaseCont highlight
SetTooltip UAFMysteriousKittenChaseCont "Chase the kitten."
```
