# UAFSolvyRegardsResponse

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1427 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyRegardsResponse`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvySendRegards`.
- **Reached from:**
  - [UAFSolvyRegards](UAFSolvyRegards.md) (option: ""Nia Aurora sends her regards and a gift to you from the Bureau."")

## Conditions and variables checked

```
$option == UAFSolvySendRegards
```

Variables / flags checked: `$option`

Variables / flags set:

```
unset $player.UAFNiaSendingRegards
$player.UAFNiaSentRegards = true
```

## Text shown

> Solvernia froze and stumbled over her words. Despite everything you've heard of her to this point, the venerable commander of the November Solvernia Battle Group was blushing like a little girl in front of you.
>
> "What?! You came here just to personally relay a message from my mother? Geez, she doesn't have to tell a stranger to do things like this..." She mumbled and averted her eyes. 
>
> "Anyway, thank you. Please transfer her gift, whatever it is, to the flagship. I'll collect it from the terminal myself. Don't get any stupid ideas! This has nothing to do with you!" The signal abruptly terminated, as if her flustered shouting was enough to disrupt the network. 
>
> You can't recall what you could have done to make her so disconcerted. Did you breach some unspoken Auroran social code? A commander showing such unprompted sentiment certainly wasn't common in the Core Worlds. You decide to go on about your business, but not without pausing to see if the Solvernia's bridge would flare the same red light as her captain's cheeks.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
unset $player.UAFNiaSendingRegards
$player.UAFNiaSentRegards = true
FireAll PopulateOptions
AdjustRepActivePerson COOPERATIVE 1
```
