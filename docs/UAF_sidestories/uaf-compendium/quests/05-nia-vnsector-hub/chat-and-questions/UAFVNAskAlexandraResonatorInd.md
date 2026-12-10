# UAFVNAskAlexandraResonatorInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 708 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskAlexandraResonatorInd`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
UAFVN isEnabled
$id == uaf_alexandra
$player.UAFAcquireResonatorStart
!$player.UAFAcquiredResonator
```

Variables / flags checked: `$id`, `$player.UAFAcquireResonatorStart`, `$player.UAFAcquiredResonator`

Condition commands: `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Can I commission you for the Acoustic Resonator Device?""** (`UAFVNAskResonatorOption`)
  - Leads to: [UAFVNAskAlexandraResonatorRespNo](UAFVNAskAlexandraResonatorRespNo.md), [UAFVNAskAlexandraResonatorResp](UAFVNAskAlexandraResonatorResp.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFVNAskResonatorOption  highlight
```
