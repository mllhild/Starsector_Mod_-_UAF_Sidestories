# UAFRoboQueenClaimMaxRepResp

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1521 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepResp`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenClaimMaxRep`.
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepInd](UAFRoboQueenClaimMaxRepInd.md) (option: "Claim the end-game reward")

## Conditions and variables checked

```
$option == UAFRoboQueenClaimMaxRep
$id == uaf_roboqueen
!$player.UAFRoboQueenClaimMaxRep
```

Variables / flags checked: `$id`, `$option`, `$player.UAFRoboQueenClaimMaxRep`

## Text shown

> "Hello $playerName, I would like to extend my congratulations to you for achieving maximum trust value with this unit. Allow me to present to you, the Solvernia's twin sister ship." the robotic queen waves her hand to the side, turning on a holographic display for you to see.

## Images shown

- Portrait of `(active person)`

## Player options

- **""Continue""** (`UAFRoboQueenClaimMaxRepCont1`)
  - Leads to: [UAFRoboQueenClaimMaxRepRespB](UAFRoboQueenClaimMaxRepRespB.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
UAFReputationRewards START_QUEST uaf_supercap_nvi_core_elite "UAFS Wings of Horizon" 60000000
```
