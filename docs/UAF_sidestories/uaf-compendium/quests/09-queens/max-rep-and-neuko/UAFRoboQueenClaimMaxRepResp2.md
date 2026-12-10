# UAFRoboQueenClaimMaxRepResp2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1530 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepResp2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenClaimMaxRep2`.
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepInd2](UAFRoboQueenClaimMaxRepInd2.md) (option: "Ask about the Assault Battleship")

## Conditions and variables checked

```
$option == UAFRoboQueenClaimMaxRep2
$id == uaf_roboqueen
!$player.UAFRoboQueenClaimMaxRep2
```

Variables / flags checked: `$id`, `$option`, `$player.UAFRoboQueenClaimMaxRep2`

## Text shown

> "I see you've taken interest on our prototype assault battleship. It is an exquisite model with untold history hidden behind its blueprint. If you're interested, I can tell you everything about her so long as its within your clearance level." she explains while horizontally scrolling past a gallery of ships until the Roria appears on her screen. Then she taps and flicks her finger up as a large holographic model shows up in between you and her. Complete with information you needed as a captain browsing for ships.

## Images shown

- Portrait of `(active person)`

## Player options

- **""Continue.""** (`UAFRoboQueenClaimMaxRepCont21`)
  - Leads to: [UAFRoboQueenClaimMaxRepRespB2](UAFRoboQueenClaimMaxRepRespB2.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
UAFReputationRewards START_QUEST uaf_supercap_roria_esvernia_siege "UAFS Roria" 1500000
```
