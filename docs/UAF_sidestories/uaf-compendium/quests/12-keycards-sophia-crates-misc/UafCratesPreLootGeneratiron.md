# UafCratesPreLootGeneratiron

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1591 · [back to chart](README.md)_

## Event name (rules.csv id)

`UafCratesPreLootGeneratiron`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_salvage1`.
- **Reached from:**
  - [UafCraesPasswordDontHavePassword](UafCraesPasswordDontHavePassword.md) (option: "Nods and acknowledges his concerns")

## Conditions and variables checked

```
$option == uaf_salvage1
```

Variables / flags checked: `$option`

## Text shown

> You ask for the destruction of the crates once the materials are safely recovered. The question of why these crates are here, and the reason for their abandonment concerned you little for now.

## Images shown

_No image change._

## Player options

- **"Recover the materials"** (`uaf_salvage`)
  - Leads to: [UafCratesLootGeneration](UafCratesLootGeneration.md)
  - Availability: always shown

## Full script

```
(empty)
```
