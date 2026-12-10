# UAFQueenClaimMaxRepRespB2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1511 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepRespB2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenClaimMaxRepCont21`.
- **Reached from:**
  - [UAFQueenClaimMaxRepResp2](UAFQueenClaimMaxRepResp2.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFQueenClaimMaxRepCont21
$id == uaf_queen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "My apologies, Captain $playerName. I was... distracted by something. May I have your attention and please look over there towards the sea. There is a ship currently docked at the military port." Aeria lowers her hand and points towards the correct direction, there is indeed a Rillaru class battlecruiser in the water. But there's something off about it, it feels extra longer and much broader? You mentioned that you saw a Rillaru but reckoned it might be different or upgraded since you don't recognize the extra tid bits here and there. The Permaisuri smiles warmly upon you and nods affirmatively.
>
> "Correct, that is indeed a Rillaru - however, more accurately known as Aeria Charlotte class Battlecruiser." you widened your eyes as she mentioned her own name. "A prototype named after me. I initially disagree with this idea... it doesn't feel right for my name to be on a warship but I digress. Its an unproven white dove of a ship, currently caged and only tasked with a ceremonial role to guard and watch over this city." she taps the back of her hand to bring up a holographic display of the ship along with transfer order next to it. "I'd like you to be the one to free this dove and test her as you see fit. I have a feeling you would be keeping her in your wing for a long time, so I would kindly ask for $global.uafg_price credits as transfer fees."
>
> "Think of it as my gift to you, Starfarer."

## Images shown

_No image change._

## Player options

- **"Buy it for $global.uafg_price credits and 3 story points."** (`UAFQueenClaimMaxRepBuy2`)
  - Leads to: [UAFQueenClaimMaxRepRespBuy2](UAFQueenClaimMaxRepRespBuy2.md)
  - Availability:
    - set disabled by [UAFQueenClaimMaxRepDisableifNeeded2](UAFQueenClaimMaxRepDisableifNeeded2.md) when `$player.credits < $global.uafg_price; $id == uaf_queen`
    - set disabled by [UAFQueenClaimMaxRepDisableifNeeded2SP](UAFQueenClaimMaxRepDisableifNeeded2SP.md) when `!UAFPlayerFleet checkStoryPoint 3; $id == uaf_queen`
    - tooltip: "You do not have enough credits."
    - tooltip: "You do not have enough story points."
- **""Maybe next time.""** (`UAFQueenClaimMaxRepReject2`)
  - Leads to: [UAFQueenClaimMaxRepRespCancel2](UAFQueenClaimMaxRepRespCancel2.md)
  - Availability: always shown

Also runs: `FireBest UAFCheckQueenMaxRepBuyDisable2` → [UAFQueenClaimMaxRepDisableifNeeded2](UAFQueenClaimMaxRepDisableifNeeded2.md), [UAFQueenClaimMaxRepDisableifNeeded2SP](UAFQueenClaimMaxRepDisableifNeeded2SP.md)

## Full script

```
UAFReputationRewards SHOW_SHIP
FireBest UAFCheckQueenMaxRepBuyDisable2
```
