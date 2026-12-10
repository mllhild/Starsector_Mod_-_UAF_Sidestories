# UAFAlexandraClaimMaxRepDisableifNeeded

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Max rep reward: Cherry Vanguard · rules.csv row 1146 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepDisableifNeeded`

## How it starts / trigger

- **Trigger:** `UAFCheckAlexandraMaxRepBuyDisable`
- **Reached from:**
  - [UAFAlexandraClaimMaxRepRespB](UAFAlexandraClaimMaxRepRespB.md) (script: "FireBest UAFCheckAlexandraMaxRepBuyDisable")

## Conditions and variables checked

```
$player.credits < $global.uafg_price
$id == uaf_alexandra
```

Variables / flags checked: `$global.uafg_price`, `$id`, `$player.credits`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFAlexandraClaimMaxRepBuy "You do not have enough credits."
SetEnabled UAFAlexandraClaimMaxRepBuy false
```
