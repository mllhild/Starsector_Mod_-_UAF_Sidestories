# UAFNiaAccept

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 864 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAccept`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `cmsn_accept`.
- **Reached from:**
  - [UAFNiaMeetsCriteria2](UAFNiaMeetsCriteria2.md) (option: "Accept UAF commission")

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == cmsn_accept
```

Variables / flags checked: `$id`, `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest CMSNTextWelcomePart1` (generic/shared menu trigger), `FireBest CMSNTextWelcomePart2` (generic/shared menu trigger), `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireBest CMSNTextWelcomePart1
UAFCommission accept
FireBest CMSNTextWelcomePart2
FireAll PopulateOptions
```
