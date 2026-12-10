# UAFFavoniusAffiliateRewardsFuel

_Quest line: Favonius: affiliate program and war memorial / Affiliate program · rules.csv row 1160 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusAffiliateRewardsFuel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAffiliateReceiveRewards`.
- **Reached from:**
  - [UAFFavoniusAffiliateYes](UAFFavoniusAffiliateYes.md) (option: "Get the rewards")

## Conditions and variables checked

```
$option == UAFAffiliateReceiveRewards
$player.UAFAffiliateDonation == uaf_donation_fuel
```

Variables / flags checked: `$option`, `$player.UAFAffiliateDonation`

Variables / flags set:

```
$player.UAFAffiliateDisableReward = true 95
```

## Text shown

_No text._

## Images shown

- Illustration `favonius_fuel` → `graphics/illustrations/casino/uaf_favonius_casino_reward_fuel.png`
- Sound/music: `PlayCustomSFX SFXGood`

## Player options

- **"Receive the rewards"** (`UAFAffiliateExit`)
  - Leads to: [UAFFavoniusAffiliateExit](UAFFavoniusAffiliateExit.md)
  - Availability: always shown

## Full script

```
$player.UAFAffiliateDisableReward = true 95
UAFAffiliateProgram RewardFuel
ShowImageVisual favonius_fuel
PlayCustomSFX SFXGood
```
