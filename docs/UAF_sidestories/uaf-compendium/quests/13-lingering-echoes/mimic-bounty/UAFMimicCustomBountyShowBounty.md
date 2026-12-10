# UAFMimicCustomBountyShowBounty

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1699 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyShowBounty`

## How it starts / trigger

- **Trigger:** `UAFMimicCustomBountyShowBounty`
- **Reached from:**
  - [UAFMimicCustomBountyHighSel](UAFMimicCustomBountyHighSel.md) (script: "FireBest UAFMimicCustomBountyShowBounty")
  - [UAFMimicCustomBountyNormalSel](UAFMimicCustomBountyNormalSel.md) (script: "FireBest UAFMimicCustomBountyShowBounty")
  - [UAFMimicCustomBountyLowSel](UAFMimicCustomBountyLowSel.md) (script: "FireBest UAFMimicCustomBountyShowBounty")

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFMimicCustomBounty_showIntel`)
  - Leads to: [UAFMimicCustomBountyShowBountyShowShips](UAFMimicCustomBountyShowBountyShowShips.md)
  - Availability: always shown

## Full script

```
Call $UAFMimicCustomBounty_ref showBountyDetail
```
