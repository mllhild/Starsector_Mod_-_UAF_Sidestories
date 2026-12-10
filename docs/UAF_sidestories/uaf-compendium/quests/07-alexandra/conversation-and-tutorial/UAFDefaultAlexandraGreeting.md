# UAFDefaultAlexandraGreeting

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 904 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
$player.UAFNiaRecommendation
$player.metUAFAlexandra
!$player.UAFMiningAssignment
```

Variables / flags checked: `$id`, `$player.UAFMiningAssignment`, `$player.UAFNiaRecommendation`, `$player.metUAFAlexandra`

## Text shown

> The assistant that you meet in the station directs you to a holo-board, similar to the device you used back in the bureau. This one however, was much more accessible and readily available. Soon after, you see the administrator appear on the holo-screen.
>
> "What brings you here, $playerName?"
> OR
> You are directed to go to the administrative building, or rather her palace as it says on your ticket. Moments after you arrive, a group of people walk out of the gate, followed shortly by the administrator. She notices you in the corner and turns to approach you.
>
> "Oh, it’s you again. Have you changed your mind about mining now?"
> OR
> After asking for directions toward the administrator building, you finally see it. It is a brutalist object that seems confused if it wishes to be a civilian or military construct.
>
> You find the administrator without her guards in her office. You make your approach. However as you do so, you feel the hairs on your neck stand. You pause, feeling the sensation of dozens of eyes watching you. Finding no culprit in the common admin workers and clerks, you warily continue. You enter the office which seems buried in paperwork. The administrator seems to notice you, asking a question.
>
> "Anything you need in this station?"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
```
