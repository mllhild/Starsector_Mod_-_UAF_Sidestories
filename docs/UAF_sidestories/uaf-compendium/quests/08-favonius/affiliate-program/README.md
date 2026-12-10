# Favonius: affiliate program and war memorial: Affiliate program

_[Favonius: affiliate program and war memorial](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFFavoniusAffiliate` (so `UAFFavoniusAffiliateXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["Option"]
  n1["Selected"]
  n2["Yes"]
  n3["UAFFavoniusAffiliateNo"]
  n4["NotYet"]
  n5["RewardsSupplies"]
  n6["RewardsFuel"]
  n7["RewardsSuppliesFuel"]
  n8["RewardsKC"]
  n9["Exit"]
  s0(["▶ Trigger: AddBarEvents"])
  s0 --> n0
  n0 -->|"Visit the Favonius Office for UAF Affiliate Program"| n1
  f0{{"⚙ UAFAffiliateProgramOptions"}}
  f0 -.-> n2
  f0 -.-> n3
  f0 -.-> n4
  n1 -.-> f0
  n2 -->|"Get the rewards (if $player.UAFAffiliateDonation == uaf_donation_supplies)"| n5
  n2 -->|"Get the rewards (if $player.UAFAffiliateDonation == uaf_donation_fuel)"| n6
  n2 -->|"Get the rewards (if $player.UAFAffiliateDonation == uaf_donation_supplies_fuel)"| n7
  n2 -->|"Get the rewards (if $player.UAFAffiliateDonation == uaf_donation_keycard)"| n8
  n2 -->|"Maybe later"| n9
  n3 -->|"Maybe later"| n9
  n4 -->|"Maybe later"| n9
  n5 -->|"Receive the rewards"| n9
  n6 -->|"Receive the rewards"| n9
  n7 -->|"Receive the rewards"| n9
  n8 -->|"Receive the rewards"| n9
  h0{{"↺ FireAll PopulateOptions"}}
  n9 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0 startNode
```


## Events

- **Favonius Affiliate**
  - [UAFFavoniusAffiliateOption](UAFFavoniusAffiliateOption.md) · `AddBarEvents`
  - [UAFFavoniusAffiliateSelected](UAFFavoniusAffiliateSelected.md) · `DialogOptionSelected` — ""We are currently checking your eligibility for our affiliate program rewards."…"
  - [UAFFavoniusAffiliateYes](UAFFavoniusAffiliateYes.md) · `UAFAffiliateProgramOptions` — ""You are eligible for this period's affiliate rewards. Would you like to claim them now?"…"
  - [UAFFavoniusAffiliateNo](UAFFavoniusAffiliateNo.md) · `UAFAffiliateProgramOptions` — ""You are currently ineligible for affiliate rewards. Please come back later."…"
  - [UAFFavoniusAffiliateNotYet](UAFFavoniusAffiliateNotYet.md) · `UAFAffiliateProgramOptions` — ""We are currently preparing your rewards. Please come back later."…"
  - [UAFFavoniusAffiliateRewardsSupplies](UAFFavoniusAffiliateRewardsSupplies.md) · `DialogOptionSelected`
  - [UAFFavoniusAffiliateRewardsFuel](UAFFavoniusAffiliateRewardsFuel.md) · `DialogOptionSelected`
  - [UAFFavoniusAffiliateRewardsSuppliesFuel](UAFFavoniusAffiliateRewardsSuppliesFuel.md) · `DialogOptionSelected`
  - [UAFFavoniusAffiliateRewardsKC](UAFFavoniusAffiliateRewardsKC.md) · `DialogOptionSelected`
  - [UAFFavoniusAffiliateExit](UAFFavoniusAffiliateExit.md) · `DialogOptionSelected`
- _END Favonius Affiliate_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$market.id` | – | [UAFFavoniusAffiliateOption](UAFFavoniusAffiliateOption.md) |
| `$player.UAFAffiliateDisableReward` | [UAFFavoniusAffiliateRewardsFuel](UAFFavoniusAffiliateRewardsFuel.md), [UAFFavoniusAffiliateRewardsKC](UAFFavoniusAffiliateRewardsKC.md), [UAFFavoniusAffiliateRewardsSupplies](UAFFavoniusAffiliateRewardsSupplies.md), [UAFFavoniusAffiliateRewardsSuppliesFuel](UAFFavoniusAffiliateRewardsSuppliesFuel.md) | [UAFFavoniusAffiliateNo](UAFFavoniusAffiliateNo.md), [UAFFavoniusAffiliateYes](UAFFavoniusAffiliateYes.md) |
| `$player.UAFAffiliateDonation` | – | [UAFFavoniusAffiliateRewardsFuel](UAFFavoniusAffiliateRewardsFuel.md), [UAFFavoniusAffiliateRewardsKC](UAFFavoniusAffiliateRewardsKC.md), [UAFFavoniusAffiliateRewardsSupplies](UAFFavoniusAffiliateRewardsSupplies.md), [UAFFavoniusAffiliateRewardsSuppliesFuel](UAFFavoniusAffiliateRewardsSuppliesFuel.md) |
| `$player.UAFNiaRecommendationInt` | – | [UAFFavoniusAffiliateOption](UAFFavoniusAffiliateOption.md) |
