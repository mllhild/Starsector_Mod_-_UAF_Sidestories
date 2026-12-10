# UAFFavoniusAffiliateYes

_Quest line: Favonius: affiliate program and war memorial / Affiliate program · rules.csv row 1155 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusAffiliateYes`

## How it starts / trigger

- **Trigger:** `UAFAffiliateProgramOptions`
- **Reached from:**
  - [UAFFavoniusAffiliateSelected](UAFFavoniusAffiliateSelected.md) (script: "FireBest UAFAffiliateProgramOptions")

## Conditions and variables checked

```
!$player.UAFAffiliateDisableReward
UAFAffiliateProgram DonationReady
```

Variables / flags checked: `$player.UAFAffiliateDisableReward`

Condition commands: `UAFAffiliateProgram`

## Text shown

> "You are eligible for this period's affiliate rewards. Would you like to claim them now?"

## Images shown

_No image change._

## Player options

- **"Get the rewards"** (`UAFAffiliateReceiveRewards`)
  - Leads to: [UAFFavoniusAffiliateRewardsSupplies](UAFFavoniusAffiliateRewardsSupplies.md), [UAFFavoniusAffiliateRewardsFuel](UAFFavoniusAffiliateRewardsFuel.md), [UAFFavoniusAffiliateRewardsSuppliesFuel](UAFFavoniusAffiliateRewardsSuppliesFuel.md), [UAFFavoniusAffiliateRewardsKC](UAFFavoniusAffiliateRewardsKC.md)
  - Availability: always shown
- **"Maybe later"** (`UAFAffiliateExit`)
  - Leads to: [UAFFavoniusAffiliateExit](UAFFavoniusAffiliateExit.md)
  - Availability: always shown

## Full script

```
(empty)
```
