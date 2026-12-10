# UAFMayuHireContEND

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1314 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireContEND`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuHireEND`.
- **Reached from:**
  - [UAFMayuHireCont1](UAFMayuHireCont1.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFmayuHireEND
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- Sound/music: `UAFPlayDefaultMusic`
- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
UAFPlayDefaultMusic
ShowDefaultVisual
UAFAccessLevel grantAccessMeiYuNovaDriveYards
EndConversation
```
