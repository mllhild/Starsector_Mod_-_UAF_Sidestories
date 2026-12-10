# UAFFavoniusAffiliateNotYet

_Quest line: Favonius: affiliate program and war memorial / Affiliate program · rules.csv row 1157 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusAffiliateNotYet`

## How it starts / trigger

- **Trigger:** `UAFAffiliateProgramOptions`
- **Reached from:**
  - [UAFFavoniusAffiliateSelected](UAFFavoniusAffiliateSelected.md) (script: "FireBest UAFAffiliateProgramOptions")

## Conditions and variables checked

```
!UAFAffiliateProgram DonationReady
```

## Text shown

> "We are currently preparing your rewards. Please come back later."

## Images shown

_No image change._

## Player options

- **"Get the rewards"** (`UAFAffiliateProgramFirstOption`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability:
    - set disabled by [UAFFavoniusAffiliateNo](UAFFavoniusAffiliateNo.md) when `$player.UAFAffiliateDisableReward`
    - set disabled by [UAFFavoniusAffiliateNotYet](UAFFavoniusAffiliateNotYet.md) when `!UAFAffiliateProgram DonationReady`
- **"Maybe later"** (`UAFAffiliateExit`)
  - Leads to: [UAFFavoniusAffiliateExit](UAFFavoniusAffiliateExit.md)
  - Availability: always shown

## Full script

```
SetEnabled UAFAffiliateProgramFirstOption false
```
