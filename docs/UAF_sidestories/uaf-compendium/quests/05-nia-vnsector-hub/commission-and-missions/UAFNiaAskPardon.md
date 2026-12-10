# UAFNiaAskPardon

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 866 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskPardon`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria
UAFRelationCheck ">" -11
UAFRelationCheck "<" 0
$player.betrayedUAF
```

Variables / flags checked: `$id`, `$player.betrayedUAF`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Apologize for withdrawing commission from UAF"** (`UAFNiaAskPardonOpt`)
  - Leads to: [UAFNiaAskPardon2](UAFNiaAskPardon2.md)
  - Availability: always shown

## Full script

```
(empty)
```
