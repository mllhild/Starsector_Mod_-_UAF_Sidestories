# mayuUAFHiddenReward

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1409 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenReward`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenRewardStartOption`.
- **Reached from:**
  - [mayuUAFHiddenRewardStart](mayuUAFHiddenRewardStart.md) (option: "She has something to discuss with you")

## Conditions and variables checked

```
$option == mayuUAFHiddenRewardStartOption
```

Variables / flags checked: `$option`

Variables / flags set:

```
$MeiYuPresent1 = true
```

## Text shown

> "Did you know that you are the top patron of our orbital works?"

## Images shown

_No image change._

## Player options

- **""What do you mean?""** (`mayuUAFHiddenRewardBegin`)
  - Leads to: [mayuUAFHiddenRewardBegin](mayuUAFHiddenRewardBegin.md)
  - Availability: always shown

## Full script

```
$MeiYuPresent1 = true
```
