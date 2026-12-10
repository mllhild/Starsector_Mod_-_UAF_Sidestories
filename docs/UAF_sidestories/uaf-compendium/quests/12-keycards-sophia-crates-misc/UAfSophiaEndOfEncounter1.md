# UAfSophiaEndOfEncounter1

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1567 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAfSophiaEndOfEncounter1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_drink_refuse`.
- **Reached from:**
  - [UAFSophiaEncounter](UAFSophiaEncounter.md) (option: "Refuse")

## Conditions and variables checked

```
$option == uaf_sophia_drink_refuse
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "Well it's your loss then, starfarer. I thought you would be more interesting. Perhaps we shall see each other again."
```

## Images shown

_No image change._

## Player options

- **"The strange woman leaves. You decide to not pay it any mind and go about your business"** (`uaf_sophia_return`)
  - Leads to: [UAfSophiaTotalEnd](UAfSophiaTotalEnd.md)
  - Availability: always shown

## Full script

```
AddText "Well it's your loss then, starfarer. I thought you would be more interesting. Perhaps we shall see each other again."
```
