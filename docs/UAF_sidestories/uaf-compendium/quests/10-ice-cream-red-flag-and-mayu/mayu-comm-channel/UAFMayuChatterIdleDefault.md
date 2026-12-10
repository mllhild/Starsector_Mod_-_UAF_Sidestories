# UAFMayuChatterIdleDefault

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1298 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuChatterIdleDefault`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_mayu
```

Variables / flags checked: `$id`, `$isPerson`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"<Chat>"** (`mayu_Idle_chat`)
  - Leads to: [UAFMayuChatterIdleSelectedDefault](UAFMayuChatterIdleSelectedDefault.md)
  - Availability: always shown

## Full script

```
(empty)
```
