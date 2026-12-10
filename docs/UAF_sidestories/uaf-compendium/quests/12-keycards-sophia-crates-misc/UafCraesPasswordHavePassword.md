# UafCraesPasswordHavePassword

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1588 · [back to chart](README.md)_

## Event name (rules.csv id)

`UafCraesPasswordHavePassword`

## How it starts / trigger

- **Trigger:** `UAFAreCratesProtected`
- **Reached from:**
  - [UafCratesPasswordCheck](UafCratesPasswordCheck.md) (script: "FireBest UAFAreCratesProtected")

## Conditions and variables checked

```
$tag:uaf_crate score:10000
UAFPassword doesHavePassword
```

Variables / flags checked: `$tag`

Condition commands: `UAFPassword`

## Text shown

> There is password to

## Images shown

_No image change._

## Player options

- **"Attempt to open crates"** (`uaf_salvage`)
  - Leads to: [UafCratesLootGeneration](UafCratesLootGeneration.md)
  - Availability: always shown

## Full script

```
UAFPassword createPassword:uaf_salvage
```
