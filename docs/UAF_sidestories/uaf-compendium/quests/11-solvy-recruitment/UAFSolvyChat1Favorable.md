# UAFSolvyChat1Favorable

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1433 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat1Favorable`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat1Opt`.
- **Reached from:**
  - [UAFSolvyChat1](UAFSolvyChat1.md) (option: ""Greetings, Admiral!"")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$option == UAFSolvyChat1Opt
UAFRelationCheck ">" 10
UAFRelationCheck "<" 26
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$player.UAFHasInitiatedSmallTalk = true 1
```

## Text shown

> "Huh, its you again. What brings you here again? Are you aware of the established restricted airspace around the fleet?" Solvernia lets out a sigh and shakes her head. "Nevermind that, not that it'll work ever since the day I made my first public appearance anyway.."
> OR
> "Greetings, again Starfarer. Have you check out the beautiful sunset over the New Auroran sky? It's very beautiful and colorful!" she said with a smile, with the aforementioned sunset lighting up the bridge around her.
> OR
> "W-What are you up to now? Have you been stalking the fleet this whole time? You can't seem to leave me alone." Solvernia complains with a pout on her face but she doesn't seem to be bothered with your relentless attempts to contact her, for now.
> OR
> "I don't have time for small talks, better make it quick starfarer. State your business." Solvernia said sternly, she tried her best to sound serious and intimidating but you can clearly see beyond that pitiful attempt. She's embarrassed to admit and probably starting to get used to seeing you again.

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
