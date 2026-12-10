# UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 983 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP`

## How it starts / trigger

- **Trigger:** `UAFCheckAlexandraNeoyselifBuyDisable`
- **Reached from:**
  - [UAFAlexandraClaimRepNeoyselifB2](UAFAlexandraClaimRepNeoyselifB2.md) (script: "FireBest UAFCheckAlexandraNeoyselifBuyDisable")

## Conditions and variables checked

```
!UAFPlayerFleet checkStoryPoint 3
$id == uaf_alexandra
```

Variables / flags checked: `$id`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTooltip UAFAlexandraClaimNeoyselifBuy "You do not have enough story points."
SetEnabled UAFAlexandraClaimNeoyselifBuy false
```
