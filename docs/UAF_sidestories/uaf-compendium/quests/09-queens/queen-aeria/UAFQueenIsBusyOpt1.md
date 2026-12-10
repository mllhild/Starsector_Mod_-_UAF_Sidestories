# UAFQueenIsBusyOpt1

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1188 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenIsBusyOpt1`

## How it starts / trigger

- **Trigger:** `BusyCheckOpt`
- **Reached from:**
  - [UAFQueenIsBusy](UAFQueenIsBusy.md) (script: "FireAll BusyCheckOpt")

## Conditions and variables checked

```
$global.isQueenBusy
```

Variables / flags checked: `$global.isQueenBusy`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Use the Forbidden Hotline Service."** (`UAFQueenPayphone`)
  - Leads to: [UAFQueenPhoning](UAFQueenPhoning.md), [UAFQueenPhoningFirstTime](UAFQueenPhoningFirstTime.md)
  - Availability:
    - costs 1 story point(s) (set by [UAFQueenIsBusyOpt1](UAFQueenIsBusyOpt1.md))
- **"Cut the comm link."** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetStoryOption UAFQueenPayphone 1 VIPPayphone ui_char_spent_story_point "You make a call"
```
