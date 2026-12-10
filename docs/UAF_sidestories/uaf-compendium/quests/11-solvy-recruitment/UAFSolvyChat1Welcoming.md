# UAFSolvyChat1Welcoming

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1434 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat1Welcoming`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat1Opt`.
- **Reached from:**
  - [UAFSolvyChat1](UAFSolvyChat1.md) (option: ""Greetings, Admiral!"")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$option == UAFSolvyChat1Opt
UAFRelationCheck ">" 25
UAFRelationCheck "<" 51
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$player.UAFHasInitiatedSmallTalk = true 1
```

## Text shown

> "You sure visit me often nowadays, what is it do you need?" Solvernia mumbles while having a bite of chocolate donut. 
> OR
> "What? do you have a message from my mother again or something? No? Okay.." she sound disappointed when she realized you're just here to greet her like usual.
> OR
> She stares at you for a bit, looking less stern. "W-What do you want now? I may be an admiral, the captain of the Solvernia class dreadnought but I can offer you nothing. It's not that I'm enjoying the small talks or anything, don't get any wrong ideas. Hmph."
> OR
> She sighs as she sees you on the screen again for god knows how many times already. She rolls her eyes and facepalms before talking to you. "You are so helpless, you know? Why visit someone like me so often like this? You are not thinking of doing anything silly and completely dumb, do you?"
> OR
> "Greetings, I am Admiral Solvernia, the commander of the - Ah! it's just you again!" Solvernia rolls her eyes and turns off the video feed angrily. Although you can't really tell what's going in there but her voice can clearly be heard as she's walking around, being mad at you. Was she aware about the call is still on? Somehow you doubt that, but then it came to your mind that you are definitely seeing the hidden, rare, feminine side of her.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
AdjustRepActivePerson COOPERATIVE 1
$player.UAFHasInitiatedSmallTalk = true 1
```
