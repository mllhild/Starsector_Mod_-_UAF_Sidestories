# UAFextrMissionReturn

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 949 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFextrMissionReturn`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$uaf_extr_returnHere score:1000
Call $extr_ref updateData
$extr_variation == COLONY
FireBest GenericMissionReturn
```

Variables / flags checked: `$extr_ref`, `$extr_variation`, `$uaf_extr_returnHere`

Condition commands: `Call`, `FireBest`

Variables / flags set:

```
$extr_completed = true
```

## Text shown

> "Impressive work, captain," Alexandra Yamato says. "I'm told that you've helped us gathered quite a lot on the intel here."

## Images shown

- Portrait of `(active person)`

## Player options

- **"Continue"** (`contact_pickAnotherGreeting`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
ShowPersonVisual
$extr_completed = true
Call $extr_ref updateStage
```
