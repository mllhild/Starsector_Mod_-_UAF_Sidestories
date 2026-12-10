# UAFMimicCustomBountyGoBackSel

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1700 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyGoBackSel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMimicCustomBounty_showOptions`.
- **Reached from:**
  - [UAFMimicCustomBountyShowBountyShowShips](UAFMimicCustomBountyShowBountyShowShips.md) (option: ""Let me think about it."")

## Conditions and variables checked

```
$option == UAFMimicCustomBounty_showOptions
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Portrait of `(active person)`

## Player options

- **"Ask about the predatory entity"** (`UAFMimicCustomBounty_high`)
  - Leads to: [UAFMimicCustomBountyHighSel](UAFMimicCustomBountyHighSel.md)
  - Availability: always shown
- **"Request to investigate the unknown contact"** (`UAFMimicCustomBounty_normal`)
  - Leads to: [UAFMimicCustomBountyNormalSel](UAFMimicCustomBountyNormalSel.md)
  - Availability: always shown
- **"Inquire about the suspicious target"** (`UAFMimicCustomBounty_low`)
  - Leads to: [UAFMimicCustomBountyLowSel](UAFMimicCustomBountyLowSel.md)
  - Availability: always shown
- **""I am not confident about this right now.""** (`contact_decline`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
ShowPersonVisual
```
