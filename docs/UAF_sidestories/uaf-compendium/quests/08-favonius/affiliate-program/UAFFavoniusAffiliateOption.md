# UAFFavoniusAffiliateOption

_Quest line: Favonius: affiliate program and war memorial / Affiliate program · rules.csv row 1153 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusAffiliateOption`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_favonius_station_market
UAFCommission UAFAccessEligibility
$player.UAFNiaRecommendationInt
```

Variables / flags checked: `$market.id`, `$player.UAFNiaRecommendationInt`

Condition commands: `UAFCommission`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Visit the Favonius Office for UAF Affiliate Program"** (`UAFAffiliateProgramCheck`)
  - Leads to: [UAFFavoniusAffiliateSelected](UAFFavoniusAffiliateSelected.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFAffiliateProgramCheck "Visit the Favonius Office for UAF Affiliate Program" Favonius's Office for the affiliate program is just right around the corner from where you are.
```
