# UAFFavoniusAffiliateRewardsKC

_Quest line: Favonius: affiliate program and war memorial / Affiliate program · rules.csv row 1162 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusAffiliateRewardsKC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAffiliateReceiveRewards`.
- **Reached from:**
  - [UAFFavoniusAffiliateYes](UAFFavoniusAffiliateYes.md) (option: "Get the rewards")

## Conditions and variables checked

```
$option == UAFAffiliateReceiveRewards
$player.UAFAffiliateDonation == uaf_donation_keycard
```

Variables / flags checked: `$option`, `$player.UAFAffiliateDonation`

Variables / flags set:

```
$player.UAFAffiliateDisableReward = true 95
```

## Text shown

_No text._

## Images shown

- Illustration `favonius_keycard` → `graphics/illustrations/casino/uaf_favonius_casino_reward_keycard.png`
- Sound/music: `PlayCustomSFX SFXGood`

## Player options

- **"Receive the rewards"** (`UAFAffiliateExit`)
  - Leads to: [UAFFavoniusAffiliateExit](UAFFavoniusAffiliateExit.md)
  - Availability: always shown

## Full script

```
$player.UAFAffiliateDisableReward = true 95
UAFAffiliateProgram RewardGrandPrize
ShowImageVisual favonius_keycard
PlayCustomSFX SFXGood
```
