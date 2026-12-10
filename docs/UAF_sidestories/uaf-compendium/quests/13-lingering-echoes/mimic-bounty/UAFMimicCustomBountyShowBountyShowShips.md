# UAFMimicCustomBountyShowBountyShowShips

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1701 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyShowBountyShowShips`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMimicCustomBounty_showIntel`.
- **Reached from:**
  - [UAFMimicCustomBountyShowBounty](UAFMimicCustomBountyShowBounty.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFMimicCustomBounty_showIntel
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Accept"** (`contact_accept`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown
- **"Reject"** (`contact_decline`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown
- **""Let me think about it.""** (`UAFMimicCustomBounty_showOptions`)
  - Leads to: [UAFMimicCustomBountyGoBackSel](UAFMimicCustomBountyGoBackSel.md)
  - Availability: always shown

## Full script

```
#Call $UAFMimicCustomBounty_ref showBountyAssessment
```
