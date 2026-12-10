# UAFCMSNAskNiaAlso

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 13 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFCMSNAskNiaAlso`

## How it starts / trigger

- **Trigger:** `CMSNAskNia`
- **Reached from:**
  - [cmsn_meetsCriteria_uaf](cmsn_meetsCriteria_uaf.md) (script: "FireAll CMSNAskNia")

## Conditions and variables checked

```
$faction.id == uaf
$market.id == uaf_eva_station_market
```

Variables / flags checked: `$faction.id`, `$market.id`

## Text shown

> "One last thing, you might want to get a cake down in the station market as a gift to The Bureau's Admin, she would appreciate that."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
