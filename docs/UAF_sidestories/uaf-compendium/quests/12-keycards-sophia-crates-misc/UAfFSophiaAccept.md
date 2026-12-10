# UAfFSophiaAccept

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1576 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAfFSophiaAccept`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_accept`.
- **Reached from:**
  - [UAFSophiaAskedForDetails5](UAFSophiaAskedForDetails5.md) (option: "Accept")
  - [UAFPhanexInit](UAFPhanexInit.md) (option: "Accept")

## Conditions and variables checked

```
$option == uaf_sophia_accept
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "I hope our cooperation will be fruitful."
```

## Images shown

_No image change._

## Player options

- **"Go back to bar"** (`uaf_sophia_return`)
  - Leads to: [UAfSophiaTotalEnd](UAfSophiaTotalEnd.md)
  - Availability: always shown

## Full script

```
AddText "I hope our cooperation will be fruitful."
UAFSophiaAgree
```
