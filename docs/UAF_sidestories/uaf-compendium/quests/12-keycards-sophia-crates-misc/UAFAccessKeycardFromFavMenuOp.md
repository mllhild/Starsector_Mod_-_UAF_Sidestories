# UAFAccessKeycardFromFavMenuOp

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1601 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAccessKeycardFromFavMenuOp`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_keycard_access`.
- **Reached from:**
  - [UAFAccessKeycardFromFavMenu](UAFAccessKeycardFromFavMenu.md) (option: "Access the Special Trade Zone")

## Conditions and variables checked

```
$option == uaf_keycard_access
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
UAFKeycardShopHandler
```
