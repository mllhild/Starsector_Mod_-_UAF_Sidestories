# UafCratesInit

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1583 · [back to chart](README.md)_

## Event name (rules.csv id)

`UafCratesInit`

## How it starts / trigger

- **Trigger:** `OpenInteractionDialog`
- Fired by the game or the mod's Java code whenever `OpenInteractionDialog` runs and the conditions below are true.

## Conditions and variables checked

```
$tag:uaf_crate score:10000
```

Variables / flags checked: `$tag`

## Text shown

> Your $shipOrFleet approaches $aOrAn $nameInText.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Proceed with the recovery and salvaging operation"** (`uaf_crates_explore`)
  - Leads to: [UafCratesPasswordCheck](UafCratesPasswordCheck.md)
  - Availability: always shown
- **"Leave the crates alone for now"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireBest UAFCrateInitText` → [UafCratesTextInitBase](UafCratesTextInitBase.md), [UafCratesTextInitGood](UafCratesTextInitGood.md), [UafCratesTextInitVeryGood](UafCratesTextInitVeryGood.md)

## Full script

```
ShowDefaultVisual
FireBest UAFCrateInitText
```
