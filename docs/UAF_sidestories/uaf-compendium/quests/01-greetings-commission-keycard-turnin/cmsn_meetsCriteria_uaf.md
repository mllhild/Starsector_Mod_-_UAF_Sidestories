# cmsn_meetsCriteria_uaf

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 10 · [back to chart](README.md)_

## Event name (rules.csv id)

`cmsn_meetsCriteria_uaf`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `cmsn_askCommission`.
- **Reached from:**
  - [UAFNiaAskForCommissionOpt](../05-nia-vnsector-hub/commission-and-missions/UAFNiaAskForCommissionOpt.md) (option: ""I'd like to be commissioned by United Aurora Federation"") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list]_
  - [uaf_cmsn_askForCommissionOpt](../12-keycards-sophia-crates-misc/uaf_cmsn_askForCommissionOpt.md) (option: ""I'd like to be commissioned by UAF"") _[Keycard store, Sophia, crates and misc hooks]_

## Conditions and variables checked

```
$option == cmsn_askCommission
$faction.id == uaf
Commission playerMeetsCriteria
!UAFCommission IsRandomSector
```

Variables / flags checked: `$faction.id`, `$option`

Condition commands: `Commission`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Thanks for the recommendation, $PersonRank""** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireAll CMSNAskNia` → [UAFCMSNAskNia](UAFCMSNAskNia.md), [UAFCMSNAskNiaAlso](UAFCMSNAskNiaAlso.md)

## Full script

```
FireAll CMSNAskNia
```
