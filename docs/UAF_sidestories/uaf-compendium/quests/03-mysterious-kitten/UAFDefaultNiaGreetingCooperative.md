# UAFDefaultNiaGreetingCooperative

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 481 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultNiaGreetingCooperative`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria
$player.metUAFNiaAuroria
UAFRelationCheck 75 101
```

Variables / flags checked: `$id`, `$player.metUAFNiaAuroria`

Condition commands: `UAFRelationCheck`

## Text shown

> You wait for a moment after you submitted the queue ticket, a brief static appears in the monitor as it forms the image.
>
> "Ah, hello $playerName, what can I do for you? today's been really busy for me, there are forms and taxes that people need to fill, and also commercial papers that needs followup, my division been contacting them but they are barely answering, so frustrating right?! ugh! I really want to relax a bit but this station needs more approval and overseeing as it is still growing, there is also this merchant that has been screwing things up near the dock, like who bring their Lava-pet around?! it absolutely melts the railing and now we need to have engineer to repair that thing! -"
>
> The woman with a white tied-up hair seems to be chatty today as she keep talking about stuffs around the station, you better state your intention before the queue line getting too long behind you.
> OR
> "Oh, $playerName, can you wait for a bit, I am feeding Inna right now, I'll come back to you soon" The woman with a tied-up hair seen to be leaving her desk, and momentarily you can see a pair of cat ears perked up on the screen. 
>
> Not long after, the Administrator back and move the kitten off from the desk, giving her the food before paying attention to you
> "Well, sorry for the delay, what do you need?"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`

## Player options

- **"Cut the comm link"** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
SetShortcut cutCommLinkPolite "ESCAPE"
```
