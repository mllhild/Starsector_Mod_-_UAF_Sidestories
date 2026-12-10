# UAFSophiaAskedForDetails

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1571 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSophiaAskedForDetails`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_introduce`.
- **Reached from:**
  - [UAFSophiaAcceptOffer](UAFSophiaAcceptOffer.md) (option: "Who are you?")

## Conditions and variables checked

```
$option == uaf_sophia_introduce
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "Right, starfarer. I had not introduced myself to you yet, haha. I always love just sipping a drink with someone first, but since we’re still waiting…"
```

## Images shown

_No image change._

## Player options

- **"Continiue"** (`uaf_sophia_appear`)
  - Leads to: [UAFSophiaAskedForDetails2](UAFSophiaAskedForDetails2.md)
  - Availability: always shown

## Full script

```
AddText "Right, starfarer. I had not introduced myself to you yet, haha. I always love just sipping a drink with someone first, but since we’re still waiting…"
```
