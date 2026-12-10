# UafCratesPasswordCheck

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1587 · [back to chart](README.md)_

## Event name (rules.csv id)

`UafCratesPasswordCheck`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_crates_explore`.
- **Reached from:**
  - [UafCratesInit](UafCratesInit.md) (option: "Proceed with the recovery and salvaging operation")

## Conditions and variables checked

```
$option == uaf_crates_explore
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFAreCratesProtected` → [UafCraesPasswordHavePassword](UafCraesPasswordHavePassword.md), [UafCraesPasswordDontHavePassword](UafCraesPasswordDontHavePassword.md)

## Full script

```
FireBest UAFAreCratesProtected
```
