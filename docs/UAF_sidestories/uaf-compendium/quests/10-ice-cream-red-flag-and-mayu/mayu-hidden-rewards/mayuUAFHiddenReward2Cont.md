# mayuUAFHiddenReward2Cont

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1420 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenReward2Cont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenReward2Cont`.
- **Reached from:**
  - [mayuUAFHiddenReward2Begin](mayuUAFHiddenReward2Begin.md) (option: "Accept the file transfer")

## Conditions and variables checked

```
$option == mayuUAFHiddenReward2Cont
```

Variables / flags checked: `$option`

## Text shown

> After a short while, the Nonayen's blueprint data has been successfully transferred to your TriPad.
>
> "With this, I hope you will use her blueprint for the sake of the federation."

## Images shown

_No image change._

## Player options

- **""I will and thank you.""** (`mayuUAFHiddenReward2Cont1`)
  - Leads to: [mayuUAFHiddenReward2Cont1](mayuUAFHiddenReward2Cont1.md)
  - Availability: always shown

## Full script

```
#UAFMeiYuYanReward
UAFCatMiniGameBPGacha uafMeiYuHiddenReward2
```
