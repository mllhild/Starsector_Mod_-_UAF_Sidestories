# UAFSolvyChat3ResponseFriendly

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1443 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat3ResponseFriendly`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat3Opt`.
- **Reached from:**
  - [UAFSolvyChat3](UAFSolvyChat3.md) (option: ""I have returned with the pastries you asked for!"")

## Conditions and variables checked

```
#id == uaf_capt_solvernia
$option == UAFSolvyChat3Opt
UAFRelationCheck ">" 50
```

Variables / flags checked: `$option`

Condition commands: `#id`, `UAFRelationCheck`

Variables / flags set:

```
$player.UAFGiftSolverniaDonuts = true 6
```

## Text shown

> "Hmm? Donuts? Is it time for break already?"
>
> She seems to be happy seeing you with the donuts.
> OR
> "You need to stop bribing people with food, you know? especially if the food are good.." Solvernia looks inside the donut bag and wonders if you got her favourite flavor. Even though she warned you casually, she helplessly fell victim to the very thing she tried to avoid.
> OR
> "You always came here bringing gifts, yet I can't return anything to you as my guard duty prevents me to do so." she says while frowning. " I hope you wouldn't mind that. M-maybe one day, I'll return the favor to you.. one way or another. Just, not now.."
> OR
> "Do you have any difficulties when spacefaring?" she says as she took a donut and munch on it. "W-what? I am not worried for you or anything, I just want you to keep delivering these without problems or delay, that's all!" she seems defensive with donut crumbs on her lips and cheeks. If only you could pull off that cliche romantic move on her right now, tsk..

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
AdjustRepActivePerson COOPERATIVE 10
AddRemoveCommodity uaf_bakery_product_2 -200 true
$player.UAFGiftSolverniaDonuts = true 6
$player.UAFHasInitiatedSmallTalk true 1
```
