# UAFSolvyChat3ResponseFavorable

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1441 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat3ResponseFavorable`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat3Opt`.
- **Reached from:**
  - [UAFSolvyChat3](UAFSolvyChat3.md) (option: ""I have returned with the pastries you asked for!"")

## Conditions and variables checked

```
#id == uaf_capt_solvernia
$option == UAFSolvyChat3Opt
UAFRelationCheck "<" 26
```

Variables / flags checked: `$option`

Condition commands: `#id`, `UAFRelationCheck`

Variables / flags set:

```
$player.UAFGiftSolverniaDonuts = true 6
```

## Text shown

> "My, thank you. You didn't have to bring me these, you know?" Solvernia says and smiles while confirming the request to ship over the pastries to her ship.
> OR
> "Oh, just in time for lunch, thanks starfarer!" she says and nods before closing the call.
> OR
> "I had my helpers fetch these earlier, so we still have some stock, still I appreciate you went out of your way for the delightful gifts. Thank you!"
> OR
> "I wonder if you have some more of these.. in your ship. Everyone have been gossiping around about how a starfarer like you are wandering around Federation space. Winning people over with pastries." she mumbles while munching a chocolate donut.
> OR
> "I am currently in the middle of something, if you don't mind - please send them over to my assistant. They will arrive via shuttle anytime soon." Solvernia thanks you and closes the call.
> OR
> "I heard you are quite close to Nia Aurora, my mother - ...is this how you get close to her? I bet she gets a lot of choco lava from you." Solvernia said with a hint of jealousy. You suddenly have a hunch and decide to look over to her main guns which were facing forward earlier, now to you.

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
