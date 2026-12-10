# UAFSolvyChat1Friendly

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1435 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat1Friendly`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat1Opt`.
- **Reached from:**
  - [UAFSolvyChat1](UAFSolvyChat1.md) (option: ""Greetings, Admiral!"")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$option == UAFSolvyChat1Opt
UAFRelationCheck ">" 50
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$player.UAFHasInitiatedSmallTalk = true 1
```

## Text shown

> "Again huh...? Why do you keep visiting me like this? Geez, what is it do you want? What is your ulterior motives.. Hmmhh.." She seems to be talking to herself as she sees you visiting her again. She doesn't even pay attention to you while trying to figure out the questions she asked to herself out loud.
> OR
> "Your persistence knows no bounds.. you know that? You do have a quality of a fighter in you, I can sense it." She sounds like praising you, but she averts her gazes while she says it while blushing lightly.
> OR
> "Will you be coming again tomorrow? perhaps bring some of the donuts with you, we can enjoy it together on breaks, I guess.." She averts her gaze as she said it. You let out a sigh of relief as she finally acknowledged and appreciated your pastry gifts. All the chaos and boredom you endured while stuck in multiple queues to buy those delicious pastries are worth it now, so you say to yourself.
>
> Wait, did she just mentioned something about letting you visit and board her ship? You wanted to ask her about that but then you remembered something about her. She is Solvernia, a living representative of the ship she commands.. and that ship, is armed with up to twenty four 608 milimeter electromagnetic railguns capable of spewing nuclear rounds on demand. You restrained yourself for now and prefer not to anger the warrior princess for now.
> OR
> "Yeah, greetings, $playerName. Heesh.. You are making me so helpless.." She whispers it, barely heard by you. "Now people just won't shut up about me getting visits from people like you, I can't seem to even catch a break from all this fuss! C-can't you just mail me and ask if we could meet somewhere in private?" She complains out loud, then she realized what she just said to you and quickly tries to recorrect herself with bright red blushes on her cheeks.
>
> "N-No, f-forget what I said! You din't hear that from me! W-wh.. what I meant to say is.. u-ummm... muuu..." she gave up and closed the line. What happened? Who knows? Either way, you're enjoying this aren't you?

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
