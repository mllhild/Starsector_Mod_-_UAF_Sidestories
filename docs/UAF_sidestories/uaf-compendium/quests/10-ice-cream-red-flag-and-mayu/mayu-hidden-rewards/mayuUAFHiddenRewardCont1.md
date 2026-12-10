# mayuUAFHiddenRewardCont1

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1412 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenRewardCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenRewardCont1`.
- **Reached from:**
  - [mayuUAFHiddenRewardCont](mayuUAFHiddenRewardCont.md) (option: "Open the file")

## Conditions and variables checked

```
$option == mayuUAFHiddenRewardCont1
```

Variables / flags checked: `$option`

## Text shown

> The complete details of Nonayen and its technical data and specification has been laid out in your screen.

## Images shown

_No image change._

## Player options

- **"Continue"** (`mayuUAFHiddenRewardCont2`)
  - Leads to: [mayuUAFHiddenRewardCont2](mayuUAFHiddenRewardCont2.md)
  - Availability: always shown

## Full script

```
UAFReputationRewards SHOW_SHIP
```
