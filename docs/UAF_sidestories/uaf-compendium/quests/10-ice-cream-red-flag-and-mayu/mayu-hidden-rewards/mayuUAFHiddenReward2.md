# mayuUAFHiddenReward2

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1418 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenReward2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenReward2StartOption`.
- **Reached from:**
  - [mayuUAFHiddenReward2Start](mayuUAFHiddenReward2Start.md) (option: "Ask about the Nonayen (YRN)'s Blueprint")

## Conditions and variables checked

```
$option == mayuUAFHiddenReward2StartOption
```

Variables / flags checked: `$option`

Variables / flags set:

```
$MeiYuPresent2 = true
```

## Text shown

> Mei Yu tilts her head and answers. "The Nonayen's blueprint? I guess you are more than qualified to have it. You've been quite useful to the federation and brought various helpful data to me."

## Images shown

_No image change._

## Player options

- **""So, I can have it?""** (`mayuUAFHiddenReward2Begin`)
  - Leads to: [mayuUAFHiddenReward2Begin](mayuUAFHiddenReward2Begin.md)
  - Availability: always shown

## Full script

```
$MeiYuPresent2 = true
```
