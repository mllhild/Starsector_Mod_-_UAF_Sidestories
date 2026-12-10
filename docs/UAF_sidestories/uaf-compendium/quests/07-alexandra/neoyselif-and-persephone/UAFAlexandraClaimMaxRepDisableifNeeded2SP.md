# UAFAlexandraClaimMaxRepDisableifNeeded2SP

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 994 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepDisableifNeeded2SP`

## How it starts / trigger

- **Trigger:** `UAFCheckAlexandraMaxRepBuyDisable2`
- **Reached from:**
  - [UAFAlexandraClaimMaxRepRespB2](UAFAlexandraClaimMaxRepRespB2.md) (script: "FireBest UAFCheckAlexandraMaxRepBuyDisable2")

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
SetTooltip UAFAlexandraClaimMaxRepBuy2 "You do not have enough story points."
SetEnabled UAFAlexandraClaimMaxRepBuy2 false
```
