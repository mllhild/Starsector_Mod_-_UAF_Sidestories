# mayuUAFHiddenRewardContEnd

_Quest line: Ice Cream Red Flag event and Mayu / Mei Yu / Nonayen hidden rewards · rules.csv row 1415 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFHiddenRewardContEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayuUAFHiddenRewardContEnd`.
- **Reached from:**
  - [mayuUAFHiddenRewardCont3](mayuUAFHiddenRewardCont3.md) (option: "Thank her and leave")

## Conditions and variables checked

```
$option == mayuUAFHiddenRewardContEnd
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
