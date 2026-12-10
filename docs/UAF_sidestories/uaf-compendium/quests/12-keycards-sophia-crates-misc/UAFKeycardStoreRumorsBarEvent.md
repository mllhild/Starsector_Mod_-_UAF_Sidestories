# UAFKeycardStoreRumorsBarEvent

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1549 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFKeycardStoreRumorsBarEvent`

## How it starts / trigger

- **Trigger:** `AddBarEvents`
- Fired by the game or the mod's Java code whenever `AddBarEvents` runs and the conditions below are true.

## Conditions and variables checked

```
!$market.isHidden
$faction.id == uaf score:10000
$market.id != uaf_favonius_station_market
!$global.UAFKeycardStoreUnlockedNarumi
!$global.UAFKeycardStoreRumors
#RollProbability 0.5
```

Variables / flags checked: `$faction.id`, `$global.UAFKeycardStoreRumors`, `$global.UAFKeycardStoreUnlockedNarumi`, `$market.id`, `$market.isHidden`

Condition commands: `#RollProbability`

## Text shown

Bar description shown in the bar menu:

> A group of rowdy unaffiliated spacers clamoring about the newly opened store in Caeli system.

## Images shown

_No image change._

## Player options

- **"Take a seat near the group and listen"** (`UAFKeycardStoreRumorsStart`)
  - Leads to: [UAFKeycardStoreRumorsBarEventStart](UAFKeycardStoreRumorsBarEventStart.md)
  - Availability: always shown

## Full script

```
AddBarEvent UAFKeycardStoreRumorsStart "Take a seat near the group and listen" "A group of rowdy unaffiliated spacers clamoring about the newly opened store in Caeli system." highlight
```
