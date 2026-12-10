# UAFMayuHireIntroCont

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1304 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireIntroCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuAnswer`.
- **Reached from:**
  - [UAFMayuHireIntro](UAFMayuHireIntro.md) (option: ""...What is it this time?"")

## Conditions and variables checked

```
$option == UAFmayuAnswer
!$global.MayuHiredIntro
```

Variables / flags checked: `$global.MayuHiredIntro`, `$option`

## Text shown

> "I told you before, no? Researcher from UAF's Research and Development department?  I received an order from the top brass. Yes, that’s right, an order," her voice trails off at the word, though not for particularly long. "I was told to collect combat data from you specifically. Apparently, they like your style of command."
>
> "I've decided to tag along with you. It's more efficient than leading my own fleet, wouldn't you agree?" She waits expectantly, as if your approval is a given.

## Images shown

_No image change._

## Player options

- **""Aren't you a researcher?" (discourage her)"** (`UAFmayuAnswerCont1`)
  - Leads to: [UAFMayuHireIntroCont1](UAFMayuHireIntroCont1.md)
  - Availability: always shown

## Full script

```
(empty)
```
