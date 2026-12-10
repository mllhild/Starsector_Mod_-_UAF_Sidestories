# UAFDefaultInariGreeting

_Quest line: Inari conversations · rules.csv row 888 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_inari score:100
$player.UAFNiaRecommendation
$player.metUAFInari
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation`, `$player.metUAFInari`

## Text shown

> You wait for your turn to be called in when the secretary finally tells you that Inari may see you now. You walk down the same hallway and go through the automated doors to see her.
> OR
> You approach the front desk only for the secretary to hand you a communication tablet and tells you that Inari is open to talk. However, she is currently busy with interplanetary affairs. You sit down in one of the sofa's and turn the communicator on.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`

## Player options

- **"Continue"** (`InariDefaultGreetingCont`)
  - Leads to: [UAFDefaultInariContinueNormal](UAFDefaultInariContinueNormal.md), [UAFDefaultInariContinueFriendly](UAFDefaultInariContinueFriendly.md), [UAFDefaultInariContinueCordial](UAFDefaultInariContinueCordial.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
```
