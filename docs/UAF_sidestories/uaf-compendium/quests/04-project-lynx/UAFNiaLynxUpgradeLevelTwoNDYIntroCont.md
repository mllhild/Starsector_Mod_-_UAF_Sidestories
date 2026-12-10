# UAFNiaLynxUpgradeLevelTwoNDYIntroCont

_Quest line: Project Lynx upgrades and final mission · rules.csv row 632 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYIntroCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageTwoNDYIntroCont`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelTwoNDYIntro](UAFNiaLynxUpgradeLevelTwoNDYIntro.md) (option: ""Christine?"")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageTwoNDYIntroCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$UAFRandomScientistFirstInteraction = true
```

## Text shown

> "I mean Administrator Aurora." She clears her throat, dismissing your question. "Anyway, I'm glad that the Lynx is operational now. I'll have you know, I conceptualized the overload active flare system, which is one of the integral parts of the Lynx's combat abilities."
>
> "Although it never reached completion, perhaps it is now possible with your help."

## Images shown

_No image change._

## Player options

- **""What do I need to do?""** (`UAFNiaLynxUpgradeStageTwoNDYIntroCont1`)
  - Leads to: [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md)
  - Availability: always shown

## Full script

```
$UAFRandomScientistFirstInteraction = true
```
