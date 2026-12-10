# UAFMayuHireIntro

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1303 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuAskWhy`.
- **Reached from:**
  - [UAFMayuHire](UAFMayuHire.md) (option: "Ask her how she knows your comms ID")

## Conditions and variables checked

```
$option == UAFmayuAskWhy
!$global.MayuHiredIntro
```

Variables / flags checked: `$global.MayuHiredIntro`, `$option`

## Text shown

> "Why? Is it really that strange? You're so... well known." She softly giggles before dismissing your curiosity, "Anyway, there's something I would like to discuss..."
>
> Provoking her might not be the best idea.

## Images shown

_No image change._

## Player options

- **""...What is it this time?""** (`UAFmayuAnswer`)
  - Leads to: [UAFMayuHireIntroCont](UAFMayuHireIntroCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
