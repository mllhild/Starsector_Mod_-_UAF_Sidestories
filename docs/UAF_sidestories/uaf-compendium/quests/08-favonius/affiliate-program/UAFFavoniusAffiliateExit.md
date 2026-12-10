# UAFFavoniusAffiliateExit

_Quest line: Favonius: affiliate program and war memorial / Affiliate program · rules.csv row 1163 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusAffiliateExit`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAffiliateExit`.
- **Reached from:**
  - [UAFFavoniusAffiliateYes](UAFFavoniusAffiliateYes.md) (option: "Maybe later")
  - [UAFFavoniusAffiliateNo](UAFFavoniusAffiliateNo.md) (option: "Maybe later")
  - [UAFFavoniusAffiliateNotYet](UAFFavoniusAffiliateNotYet.md) (option: "Maybe later")
  - [UAFFavoniusAffiliateRewardsSupplies](UAFFavoniusAffiliateRewardsSupplies.md) (option: "Receive the rewards")
  - [UAFFavoniusAffiliateRewardsFuel](UAFFavoniusAffiliateRewardsFuel.md) (option: "Receive the rewards")
  - [UAFFavoniusAffiliateRewardsSuppliesFuel](UAFFavoniusAffiliateRewardsSuppliesFuel.md) (option: "Receive the rewards")
  - [UAFFavoniusAffiliateRewardsKC](UAFFavoniusAffiliateRewardsKC.md) (option: "Receive the rewards")

## Conditions and variables checked

```
$option == UAFAffiliateExit
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
ShowDefaultVisual
```
