# mayuUAFHiddenReward2Start

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1417 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenReward2Start`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_mayu score:1000
$market.id == uaf_nova_drive_yards_market
UAFMeiYuYanMeterCheck 100 100
$MeiYuPresent1
!$MeiYuPresent2
```

Variables / flags checked: `$MeiYuPresent1`, `$MeiYuPresent2`, `$id`, `$isPerson`, `$market.id`

Condition commands: `UAFMeiYuYanMeterCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Ask about the Nonayen (YRN)'s Blueprint"** (`mayuUAFHiddenReward2StartOption`)
  - Leads to: [mayuUAFHiddenReward2](mayuUAFHiddenReward2.md)
  - Availability: always shown

## Full script

```
SetOptionColor mayuUAFHiddenReward2StartOption highlight
```
