# UAFAlexandraClaimMaxRepDisableifNeeded2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 993 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepDisableifNeeded2`

## How it starts / trigger

- **Trigger:** `UAFCheckAlexandraMaxRepBuyDisable2`
- **Reached from:**
  - [UAFAlexandraClaimMaxRepRespB2](UAFAlexandraClaimMaxRepRespB2.md) (script: "FireBest UAFCheckAlexandraMaxRepBuyDisable2")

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
SetTooltip UAFAlexandraClaimMaxRepBuy2 "You do not have enough credits."
SetEnabled UAFAlexandraClaimMaxRepBuy2 false
```
