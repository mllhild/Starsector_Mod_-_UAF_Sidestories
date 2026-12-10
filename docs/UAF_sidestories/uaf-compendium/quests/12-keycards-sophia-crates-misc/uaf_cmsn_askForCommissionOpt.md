# uaf_cmsn_askForCommissionOpt

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1593 · [back to chart](README.md)_

## Event name (rules.csv id)

`uaf_cmsn_askForCommissionOpt`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$faction.id == uaf score:10000
UAFCommission personCanGiveCommission
!Commission hasFactionCommission
```

Variables / flags checked: `$faction.id`, `$isPerson`

Condition commands: `UAFCommission`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I'd like to be commissioned by UAF""** (`cmsn_askCommission`)
  - Leads to: [cmsn_meetsCriteria_uaf](../01-greetings-commission-keycard-turnin/cmsn_meetsCriteria_uaf.md) _[Fleet greetings, Nia commission intro, keycard turn-in]_, [UAFNiaAskForCommissionOptCriteriaMet](../05-nia-vnsector-hub/commission-and-missions/UAFNiaAskForCommissionOptCriteriaMet.md) _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list]_, [UAFNiaDoesNotMeetCriteria](../05-nia-vnsector-hub/commission-and-missions/UAFNiaDoesNotMeetCriteria.md) _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list]_, [UAFNiaMeetsCriteria](../05-nia-vnsector-hub/commission-and-missions/UAFNiaMeetsCriteria.md) _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list]_
  - Availability:
    - set disabled by [UAFNiaDoesNotMeetCriteria](../05-nia-vnsector-hub/commission-and-missions/UAFNiaDoesNotMeetCriteria.md) when `$id == uaf_niaauroria; $option == cmsn_askCommission; !UAFCommission playerMeetsCriteria`

## Full script

```
(empty)
```
