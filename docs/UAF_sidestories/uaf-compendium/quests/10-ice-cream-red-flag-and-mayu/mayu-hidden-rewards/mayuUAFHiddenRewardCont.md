# mayuUAFHiddenRewardCont

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1411 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenRewardCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenRewardCont`.
- **Reached from:**
  - [mayuUAFHiddenRewardBegin](mayuUAFHiddenRewardBegin.md) (option: ""Really?"")

## Conditions and variables checked

```
$option == mayuUAFHiddenRewardCont
```

Variables / flags checked: `$option`

## Text shown

> "Yes, the reward is a prototype ship called Nonayen-class capital ship. I'll send you the ship file so you can see the details for yourself."

## Images shown

_No image change._

## Player options

- **"Open the file"** (`mayuUAFHiddenRewardCont1`)
  - Leads to: [mayuUAFHiddenRewardCont1](mayuUAFHiddenRewardCont1.md)
  - Availability: always shown

## Full script

```
UAFReputationRewards START_QUEST uaf_yrn_nonayen_classified "UAFS Lisianthus" 0
```
