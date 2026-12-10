# UAFDefaultInariContinueFriendly

_Quest line: Inari conversations · rules.csv row 890 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariContinueFriendly`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `InariDefaultGreetingCont`.
- **Reached from:**
  - [UAFDefaultInariGreeting](UAFDefaultInariGreeting.md) (option: "Continue")

## Conditions and variables checked

```
$option == InariDefaultGreetingCont
UAFRelationCheck 50 76
```

Variables / flags checked: `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> You watch Inari quickly fix up her uniform as you enter. "Apologise captain, just doing my best to look my best." She said with a wink. "Now then, is there anything you wish to discuss with me?"
> OR
> Inari was on call with Nia, as soon as she noticed $playerName in her presence she decided to wrap things up "We can discuss the situation later Nia, I have other matters to attend too." she ends the call and places her hands together "The joys to be a freelance~ Anyways, do you need anything captain?"
> OR
> "Why hello Captain~" she smiles as she brushes her hair over her ears with her hand. "Have you considered joining my genetics program? You would make a great volunteer." She smiles as she cedes the floor to you and what you wish to discuss with her.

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
