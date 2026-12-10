# mayuUAFHiddenReward2ContEnd

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1422 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenReward2ContEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenReward2ContEnd`.
- **Reached from:**
  - [mayuUAFHiddenReward2Cont1](mayuUAFHiddenReward2Cont1.md) (option: "Leave")

## Conditions and variables checked

```
$option == mayuUAFHiddenReward2ContEnd
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
EndConversation
```
