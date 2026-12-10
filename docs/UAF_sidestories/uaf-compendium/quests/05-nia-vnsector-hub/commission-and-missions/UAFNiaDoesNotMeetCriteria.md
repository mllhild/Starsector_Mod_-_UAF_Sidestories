# UAFNiaDoesNotMeetCriteria

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 861 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaDoesNotMeetCriteria`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `cmsn_askCommission`.
- **Reached from:**
  - [UAFNiaAskForCommissionOpt](UAFNiaAskForCommissionOpt.md) (option: ""I'd like to be commissioned by United Aurora Federation"")
  - [uaf_cmsn_askForCommissionOpt](../../12-keycards-sophia-crates-misc/uaf_cmsn_askForCommissionOpt.md) (option: ""I'd like to be commissioned by UAF"") _[Keycard store, Sophia, crates and misc hooks]_

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == cmsn_askCommission
!UAFCommission playerMeetsCriteria
```

Variables / flags checked: `$id`, `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest CMSNTextUnsuited` (generic/shared menu trigger)

## Full script

```
SetEnabled cmsn_askCommission false
FireBest CMSNTextUnsuited
UAFCommission printRequirements
```
