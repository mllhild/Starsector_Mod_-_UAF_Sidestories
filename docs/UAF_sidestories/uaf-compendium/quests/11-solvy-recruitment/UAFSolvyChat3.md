# UAFSolvyChat3

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1440 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat3`

## How it starts / trigger

- **Trigger:** `PopulateSolvyChatOptions`
- **Reached from:**
  - [UAFSolvyChatInitiator](UAFSolvyChatInitiator.md) (script: "FireAll PopulateSolvyChatOptions")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$player.UAFUsedSolvyChat2
!$player.UAFGiftSolverniaDonuts
PlayerHasCargo uaf_bakery_product_2 200
```

Variables / flags checked: `$id`, `$player.UAFGiftSolverniaDonuts`, `$player.UAFUsedSolvyChat2`

Condition commands: `PlayerHasCargo`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I have returned with the pastries you asked for!""** (`UAFSolvyChat3Opt`)
  - Leads to: [UAFSolvyChat3ResponseFavorable](UAFSolvyChat3ResponseFavorable.md), [UAFSolvyChat3ResponseWelcoming](UAFSolvyChat3ResponseWelcoming.md), [UAFSolvyChat3ResponseFriendly](UAFSolvyChat3ResponseFriendly.md)
  - Availability: always shown

## Full script

```
(empty)
```
