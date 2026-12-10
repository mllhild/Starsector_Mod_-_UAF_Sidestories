# UAFQueenClaimMaxRepResp

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1500 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenClaimMaxRepResp`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenClaimMaxRep`.
- **Reached from:**
  - [UAFQueenClaimMaxRepInd](UAFQueenClaimMaxRepInd.md) (option: "Claim the end-game reward")

## Conditions and variables checked

```
$option == UAFQueenClaimMaxRep
$id == uaf_queen
!$player.UAFQueenClaimMaxRep
```

Variables / flags checked: `$id`, `$option`, `$player.UAFQueenClaimMaxRep`

## Text shown

> "Congratulations, starfarer. You have earned my trust. I'm sure you have a lot of questions about us.. or even me in fact. Sadly, I don't think we.. or rather, I am not ready for that kind of conversation just yet.." the Permaisuri frowns. "Well, you've clearly gone this far to win me over and I'm sure you're expecting some kind of reward for your trouble, no?"

## Images shown

- Portrait of `(active person)`

## Player options

- **""Continue.""** (`UAFQueenClaimMaxRepCont1`)
  - Leads to: [UAFQueenClaimMaxRepRespB](UAFQueenClaimMaxRepRespB.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
UAFReputationRewards START_QUEST uaf_supercap_slv_core_elite "UAFS Royal Spear" 60000000
```
