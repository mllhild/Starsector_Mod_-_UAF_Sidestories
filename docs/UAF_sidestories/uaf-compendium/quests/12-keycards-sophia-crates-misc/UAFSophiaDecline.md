# UAFSophiaDecline

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1577 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSophiaDecline`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_refuse`.
- **Reached from:**
  - [UAFSophiaAskedForDetails5](UAFSophiaAskedForDetails5.md) (option: "Refuse")
  - [UAFPhanexInit](UAFPhanexInit.md) (option: "Refuse")

## Conditions and variables checked

```
$option == uaf_sophia_refuse
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "Unfortunate. It is a shame we could not come to an accord. Safe travels, starfarer."
```

## Images shown

_No image change._

## Player options

- **"Go back to bar"** (`uaf_sophia_return`)
  - Leads to: [UAfSophiaTotalEnd](UAfSophiaTotalEnd.md)
  - Availability: always shown

## Full script

```
AddText "Unfortunate. It is a shame we could not come to an accord. Safe travels, starfarer."
```
