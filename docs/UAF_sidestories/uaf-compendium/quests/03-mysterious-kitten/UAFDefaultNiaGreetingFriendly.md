# UAFDefaultNiaGreetingFriendly

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 480 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultNiaGreetingFriendly`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria
$player.metUAFNiaAuroria
UAFRelationCheck 50 76
```

Variables / flags checked: `$id`, `$player.metUAFNiaAuroria`

Condition commands: `UAFRelationCheck`

## Text shown

> "Speak." The woman with a tied-up white hair says in strict manner, appearing to not looking at the monitor.
>
> "Hmm? oh its you again $playerName . Well, what do you need?" She stares at you, having gotten the administrator attention, you better speak quickly.
> OR
> You wait for a moment after you insert your queue ticket.
>
> "Hello $playerName, what brings you to the bureau today? hope its not a problem." The woman with tied-up hair asks in a welcoming tone.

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
