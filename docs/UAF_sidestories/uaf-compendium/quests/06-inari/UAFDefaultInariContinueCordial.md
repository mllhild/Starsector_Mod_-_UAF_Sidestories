# UAFDefaultInariContinueCordial

_Quest line: Inari conversations · rules.csv row 891 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariContinueCordial`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `InariDefaultGreetingCont`.
- **Reached from:**
  - [UAFDefaultInariGreeting](UAFDefaultInariGreeting.md) (option: "Continue")

## Conditions and variables checked

```
$option == InariDefaultGreetingCont
UAFRelationCheck 75 101
```

Variables / flags checked: `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> She turns to you with a joyful smile, her tail shoot up in excitement when she notices you. "Well, if it isn't my favorite captain.~ Is there something you need or perhaps something you want to tell me personally~." Her ears flicker and her tail wags back and forth with interest in what you have to say.
> OR
> "Captain $playerName,.~ It makes me happy you would come back to talk to me again.~" Her tail wags from side to side. "Shall we talk about your adventures over some wine and cheese?" 
> OR
> "From the distance stars, you return to me." she chuckles softly with a tender hearted smile "I would love to give you a hug captain. If only to grant you some comfort from the burdens space travel may bring. But I am afraid that is not within my in a position to do so." She says observantly "Now,~ How are you feeling?"
>
> She lifts her hands and waves goodbye slowly "Goodbye Captain, may the glory of Her Majesty and her people give you the strength to carry on."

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
