# UAFDefaultInariContinueNormal

_Quest line: Inari conversations · rules.csv row 889 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariContinueNormal`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `InariDefaultGreetingCont`.
- **Reached from:**
  - [UAFDefaultInariGreeting](UAFDefaultInariGreeting.md) (option: "Continue")

## Conditions and variables checked

```
$option == InariDefaultGreetingCont
UAFRelationCheck -1 51
```

Variables / flags checked: `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> Inari looks at you professionally "Greetings to you captain $playerName, what is it you wish to ask from the nobles?"
> OR
> Inari is busy with some paperwork, she glances at you quickly and waves her hand swiftly before focusing on what she's writing on. "Kindly skip the pleasantries for now captain, interplanetary affairs can be such a chore."
> OR
> Inari looks back at you attentively, her ears perkes up to listen. "House Fayette may now hear your request captain."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
