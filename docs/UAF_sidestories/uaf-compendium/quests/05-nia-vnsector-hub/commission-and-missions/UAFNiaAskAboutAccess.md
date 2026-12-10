# UAFNiaAskAboutAccess

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 839 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAboutAccess`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
UAFRelationCheck "<" 30
!Commission hasFactionCommission
```

Variables / flags checked: `$id`

Condition commands: `UAFRelationCheck`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""How do I gain access to UAF infrastructures?""** (`uaf_askhowtocomm`)
  - Leads to: [UAFNiaAskAboutAccessAsked](UAFNiaAskAboutAccessAsked.md)
  - Availability: always shown

## Full script

```
(empty)
```
