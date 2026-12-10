# UAFNiaAskForCommissionOptCriteriaMet

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 845 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskForCommissionOptCriteriaMet`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `cmsn_askCommission`.
- **Reached from:**
  - [UAFNiaAskForCommissionOpt](UAFNiaAskForCommissionOpt.md) (option: ""I'd like to be commissioned by United Aurora Federation"")
  - [uaf_cmsn_askForCommissionOpt](../../12-keycards-sophia-crates-misc/uaf_cmsn_askForCommissionOpt.md) (option: ""I'd like to be commissioned by UAF"") _[Keycard store, Sophia, crates and misc hooks]_

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
$option == cmsn_askCommission
Commission playerMeetsCriteria
```

Variables / flags checked: `$id`, `$option`

Condition commands: `Commission`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Continue"** (`cmsn_continueMeetsReq`)
  - Leads to: [UAFNiaMeetsCriteria2](UAFNiaMeetsCriteria2.md)
  - Availability: always shown

Also runs: `FireBest CMSNTextSuitedPart1` (generic/shared menu trigger)

## Full script

```
FireBest CMSNTextSuitedPart1
```
