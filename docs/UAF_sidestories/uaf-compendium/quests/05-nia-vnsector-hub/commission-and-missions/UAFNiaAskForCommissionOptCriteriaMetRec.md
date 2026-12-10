# UAFNiaAskForCommissionOptCriteriaMetRec

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 846 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskForCommissionOptCriteriaMetRec`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `cmsn_askCommissionRec`.
- **Reached from:**
  - [UAFNiaAskForCommissionOptRec](UAFNiaAskForCommissionOptRec.md) (option: ""I have a recommendation to apply for UAF Commission from $global.UAF_RecommendationSeal"")

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
$option == cmsn_askCommissionRec
Commission playerMeetsCriteria
$player.hasUAFRecommendation
```

Variables / flags checked: `$id`, `$option`, `$player.hasUAFRecommendation`

Condition commands: `Commission`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Continue"** (`cmsn_continueMeetsReq`)
  - Leads to: [UAFNiaMeetsCriteria2](UAFNiaMeetsCriteria2.md)
  - Availability: always shown

Also runs: `FireBest CMSNTextSuitedPart1Rec` → [UAFNiaTextSuitedP1WithRecommendation](UAFNiaTextSuitedP1WithRecommendation.md)

## Full script

```
FireBest CMSNTextSuitedPart1Rec
```
