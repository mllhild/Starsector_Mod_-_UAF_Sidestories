# UAFPhanexInit

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1580 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFPhanexInit`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_solvi_guns_fire`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$option == uaf_solvi_guns_fire
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Accept"** (`uaf_sophia_accept`)
  - Leads to: [UAfFSophiaAccept](UAfFSophiaAccept.md)
  - Availability: always shown
- **"Refuse"** (`uaf_sophia_refuse`)
  - Leads to: [UAFSophiaDecline](UAFSophiaDecline.md)
  - Availability: always shown

## Full script

```
(empty)
```
