# UafCratesLootGeneration

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1590 · [back to chart](README.md)_

## Event name (rules.csv id)

`UafCratesLootGeneration`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_salvage`.
- **Reached from:**
  - [UafCraesPasswordHavePassword](UafCraesPasswordHavePassword.md) (option: "Attempt to open crates")
  - [UafCratesPreLootGeneratiron](UafCratesPreLootGeneratiron.md) (option: "Recover the materials")

## Conditions and variables checked

```
$option == uaf_salvage
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
UAFGenerateCrateLoot
```
