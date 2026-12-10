# UAFNiaMeetsCriteria2

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 863 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaMeetsCriteria2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `cmsn_continueMeetsReq`.
- **Reached from:**
  - [UAFNiaAskForCommissionOptCriteriaMet](UAFNiaAskForCommissionOptCriteriaMet.md) (option: "Continue")
  - [UAFNiaAskForCommissionOptCriteriaMetRec](UAFNiaAskForCommissionOptCriteriaMetRec.md) (option: "Continue")
  - [UAFNiaMeetsCriteria](UAFNiaMeetsCriteria.md) (option: "Continue")

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == cmsn_continueMeetsReq
```

Variables / flags checked: `$id`, `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Accept UAF commission"** (`cmsn_accept`)
  - Leads to: [UAFNiaAccept](UAFNiaAccept.md)
  - Availability: always shown
- **""Perhaps I'm not quite ready for this.""** (`cmsn_cancel`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

Also runs: `FireBest CMSNTextSuitedPart2` (generic/shared menu trigger)

## Full script

```
Commission printInfo
FireBest CMSNTextSuitedPart2
```
