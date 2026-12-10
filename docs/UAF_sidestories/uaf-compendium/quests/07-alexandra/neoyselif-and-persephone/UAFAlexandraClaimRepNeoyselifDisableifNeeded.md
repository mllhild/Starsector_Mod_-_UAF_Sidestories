# UAFAlexandraClaimRepNeoyselifDisableifNeeded

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 982 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimRepNeoyselifDisableifNeeded`

## How it starts / trigger

- **Trigger:** `UAFCheckAlexandraNeoyselifBuyDisable`
- **Reached from:**
  - [UAFAlexandraClaimRepNeoyselifB2](UAFAlexandraClaimRepNeoyselifB2.md) (script: "FireBest UAFCheckAlexandraNeoyselifBuyDisable")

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
SetTooltip UAFAlexandraClaimNeoyselifBuy "You do not have enough credits."
SetEnabled UAFAlexandraClaimNeoyselifBuy false
```
