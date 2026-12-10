# UAFDefaultScreenAfterDialogs

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1563 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultScreenAfterDialogs`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_default_menu`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$option == uaf_default_menu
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
UAFKeycardDefault
```
