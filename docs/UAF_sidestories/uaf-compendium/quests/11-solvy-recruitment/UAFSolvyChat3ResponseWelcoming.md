# UAFSolvyChat3ResponseWelcoming

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1442 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat3ResponseWelcoming`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat3Opt`.
- **Reached from:**
  - [UAFSolvyChat3](UAFSolvyChat3.md) (option: ""I have returned with the pastries you asked for!"")

## Conditions and variables checked

```
#id == uaf_capt_solvernia
$option == UAFSolvyChat3Opt
UAFRelationCheck ">" 25
UAFRelationCheck "<" 51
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
> "Wanna meet on break time? Let's sync up our time together so that we can eat together in the cafetaria, you brought this after all." you agreed and suggested a nice place to have a snack somewhere at the EVA orbital anchorage station. You mentioned it would have a perfect place to watch the beautiful sunset together.
>
> As you waited for her at the cafeteria, you noticed a familiar ship silhouette appearing on the horizon as it stopped conveniently right next to the evening sunset. It din't take long before Solvernia to fly and meet you in person as she sits in front of you confidently with a smile. "Enjoying the view, starfarer~? Not everyone gets to see two sides of me at the same time~"
>
> "Now, where's my donuts? I call first dip on the big one!"
> OR
> "Which flavours do you get?" You show a box to her which contain a bunch of chocolate donuts, her favorite. "Perfect, why don't you come over and let's take a break together?"
> OR
> As you're already adjusting yourself to this new routine of buying donuts for this albino admiral, she humbly thanks you for your time and glares at you with her heterochromia eyes. You never noticed it until now but her eyes, they are shining subtly like rainbow. "You kept buying me foods, I appreciate it. Thank you as always, $playerName."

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
