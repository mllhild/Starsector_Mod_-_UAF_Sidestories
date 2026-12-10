# UAFMayuHireConvEnd

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1319 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireConvEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayu_convEnd`.
- **Reached from:**
  - [UAFMayuHireChangeMind](UAFMayuHireChangeMind.md) (option: "Cut the comm link")

## Conditions and variables checked

```
$option == UAFmayu_convEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`
- Sound/music: `UAFPlayDefaultMusic`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
UAFPlayDefaultMusic
EndConversation
```
