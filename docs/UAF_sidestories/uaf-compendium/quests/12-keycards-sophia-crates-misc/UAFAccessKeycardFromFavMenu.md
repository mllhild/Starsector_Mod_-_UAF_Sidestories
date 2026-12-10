# UAFAccessKeycardFromFavMenu

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1600 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAccessKeycardFromFavMenu`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$market.id == uaf_favonius_station_market
$global.uaf_have_perm_for_shop
$hasMarket
$menuState == main
```

Variables / flags checked: `$global.uaf_have_perm_for_shop`, `$hasMarket`, `$market.id`, `$menuState`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Access the Special Trade Zone"** (`uaf_keycard_access`)
  - Leads to: [UAFAccessKeycardFromFavMenuOp](UAFAccessKeycardFromFavMenuOp.md)
  - Availability:
    - tooltip: "Access Keycard Shop"

## Full script

```
SetOptionColor uaf_keycard_access highlight
SetTooltip uaf_keycard_access "Access Keycard Shop"
```
