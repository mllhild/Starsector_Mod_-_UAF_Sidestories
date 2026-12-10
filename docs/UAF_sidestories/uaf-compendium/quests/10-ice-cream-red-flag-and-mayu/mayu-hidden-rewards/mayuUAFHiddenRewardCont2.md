# mayuUAFHiddenRewardCont2

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1413 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenRewardCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenRewardCont2`.
- **Reached from:**
  - [mayuUAFHiddenRewardCont1](mayuUAFHiddenRewardCont1.md) (option: "Continue")

## Conditions and variables checked

```
$option == mayuUAFHiddenRewardCont2
```

Variables / flags checked: `$option`

## Text shown

> "What do you think? I believe she will be a great help to your fleet and to the federation's cause."

## Images shown

- Portrait of `(active person)`

## Player options

- **""The ship looks unique and strong, indeed.""** (`mayuUAFHiddenRewardCont3`)
  - Leads to: [mayuUAFHiddenRewardCont3](mayuUAFHiddenRewardCont3.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
```
