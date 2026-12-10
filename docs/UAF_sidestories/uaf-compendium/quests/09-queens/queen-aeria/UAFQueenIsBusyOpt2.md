# UAFQueenIsBusyOpt2

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1189 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenIsBusyOpt2`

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

- **"Offer a huge sum of credits for an emergency meeting."** (`UAFQueenPayphoneMoney`)
  - Leads to: [UAFQueenPhoningMoney](UAFQueenPhoningMoney.md), [UAFQueenPhoningMoneyFirstTime](UAFQueenPhoningMoneyFirstTime.md)
  - Availability: always shown

## Full script

```
UAFConfirmModal UAFQueenPayphoneMoney ui_char_spent_story_point credits 100000
```
