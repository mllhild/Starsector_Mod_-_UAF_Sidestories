# mayuUAFHiddenRewardStart

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1408 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenRewardStart`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_mayu score:1000
$market.id == uaf_nova_drive_yards_market
UAFMeiYuYanMeterCheck 50 100
!$MeiYuPresent1
```

Variables / flags checked: `$MeiYuPresent1`, `$id`, `$isPerson`, `$market.id`

Condition commands: `UAFMeiYuYanMeterCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"She has something to discuss with you"** (`mayuUAFHiddenRewardStartOption`)
  - Leads to: [mayuUAFHiddenReward](mayuUAFHiddenReward.md)
  - Availability: always shown

## Full script

```
SetOptionColor mayuUAFHiddenRewardStartOption highlight
```
