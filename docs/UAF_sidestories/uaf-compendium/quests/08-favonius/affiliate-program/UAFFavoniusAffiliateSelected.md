# UAFFavoniusAffiliateSelected

_Quest line: Favonius: affiliate program and war memorial / Affiliate program · rules.csv row 1154 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusAffiliateSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAffiliateProgramCheck`.
- **Reached from:**
  - [UAFFavoniusAffiliateOption](UAFFavoniusAffiliateOption.md) (bar event: "Visit the Favonius Office for UAF Affiliate Program")

## Conditions and variables checked

```
$option == UAFAffiliateProgramCheck
```

Variables / flags checked: `$option`

## Text shown

> "We are currently checking your eligibility for our affiliate program rewards."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFAffiliateProgramOptions` → [UAFFavoniusAffiliateYes](UAFFavoniusAffiliateYes.md), [UAFFavoniusAffiliateNo](UAFFavoniusAffiliateNo.md), [UAFFavoniusAffiliateNotYet](UAFFavoniusAffiliateNotYet.md)

## Full script

```
FireBest UAFAffiliateProgramOptions
#ShowImageVisual favonius_casino
```
