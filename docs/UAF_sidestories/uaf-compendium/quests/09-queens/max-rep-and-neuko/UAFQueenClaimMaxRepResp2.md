# UAFQueenClaimMaxRepResp2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1510 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepResp2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenClaimMaxRep2`.
- **Reached from:**
  - [UAFQueenClaimMaxRepInd2](UAFQueenClaimMaxRepInd2.md) (option: "Claim a special ship")

## Conditions and variables checked

```
$option == UAFQueenClaimMaxRep2
$id == uaf_queen
!$player.UAFQueenClaimMaxRep2
```

Variables / flags checked: `$id`, `$option`, `$player.UAFQueenClaimMaxRep2`

## Text shown

> Aeria notices you as you enter her office, barely lit by moonlight since the curtains were left open and lights off. "Ah, you're here - $playerName. You're here at last. I'm sorry for making you come here so late but there's something I'd like to show to you." She drops with whatever she was doing and waves her hand, signaling you to follow her as she heads toward the balcony. Her bright royal blue hair blowing in the cold nightly wind as it breezes into the room when she opens the sliding glass door. Leaning on the balustrade, she gazes on the night cityscape around them with a subtle smile. "Do you ever get to have a small moment like this to just... relax and enjoy small things like this out there in the Sector?"
>
> After a brief moment of windy silence, she then extends her hand up towards the bright starry sky, the very same sky you always fly and live in as a starfarer. You would notice her about to say something as her lips movement and body language suggests but it seems she decided to hold in it... for now.

## Images shown

- Portrait of `(active person)`

## Player options

- **""...""** (`UAFQueenClaimMaxRepCont21`)
  - Leads to: [UAFQueenClaimMaxRepRespB2](UAFQueenClaimMaxRepRespB2.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
UAFReputationRewards START_QUEST uaf_yrn_aeria_charlotte_flagship "UAFS Aeria Charlotte (YRN)" 1000000
```
