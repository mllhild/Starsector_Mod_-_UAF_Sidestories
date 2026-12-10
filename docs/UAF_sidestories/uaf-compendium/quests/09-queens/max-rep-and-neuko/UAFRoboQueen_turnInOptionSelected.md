# UAFRoboQueen_turnInOptionSelected

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1544 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueen_turnInOptionSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `neukoCoreExchange_selectStandardAICore`.
- **Reached from:**
  - [UAFRoboQueen_playerHasOption](UAFRoboQueen_playerHasOption.md) (option: "Select standard AI Core to Exchange")

## Conditions and variables checked

```
$option == neukoCoreExchange_selectStandardAICore
SetTextHighlights neukoCoreExchange_selectStandardAICore
```

Variables / flags checked: `$option`

Condition commands: `SetTextHighlights`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
UAFNeukoCoreExchange selectVanillaAICoreExchange
```
