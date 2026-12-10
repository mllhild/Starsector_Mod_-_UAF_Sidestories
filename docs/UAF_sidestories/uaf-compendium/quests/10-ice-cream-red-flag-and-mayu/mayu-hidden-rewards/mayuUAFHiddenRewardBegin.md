# mayuUAFHiddenRewardBegin

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1410 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenRewardBegin`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenRewardBegin`.
- **Reached from:**
  - [mayuUAFHiddenReward](mayuUAFHiddenReward.md) (option: ""What do you mean?"")

## Conditions and variables checked

```
$option == mayuUAFHiddenRewardBegin
```

Variables / flags checked: `$option`

## Text shown

> "That means, I want to reward you for your contributions and patronage."

## Images shown

_No image change._

## Player options

- **""Really?""** (`mayuUAFHiddenRewardCont`)
  - Leads to: [mayuUAFHiddenRewardCont](mayuUAFHiddenRewardCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
