# mayuUAFHiddenRewardCont3

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1414 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenRewardCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenRewardCont3`.
- **Reached from:**
  - [mayuUAFHiddenRewardCont2](mayuUAFHiddenRewardCont2.md) (option: ""The ship looks unique and strong, indeed."")

## Conditions and variables checked

```
$option == mayuUAFHiddenRewardCont3
```

Variables / flags checked: `$option`

## Text shown

> "That's true. I already sent an order to the staff of our shipyard; they will send you the Nonayen to your fleet in a short while."

## Images shown

_No image change._

## Player options

- **"Thank her and leave"** (`mayuUAFHiddenRewardContEnd`)
  - Leads to: [mayuUAFHiddenRewardContEnd](mayuUAFHiddenRewardContEnd.md)
  - Availability: always shown

## Full script

```
AddShip $global.uafg_ship
UAFReputationRewards MEMORY_CLEANUP
```
