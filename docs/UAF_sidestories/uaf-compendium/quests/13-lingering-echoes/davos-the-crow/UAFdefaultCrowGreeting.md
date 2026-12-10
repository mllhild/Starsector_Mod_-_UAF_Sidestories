# UAFdefaultCrowGreeting

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1690 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFdefaultCrowGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_rear_admiral_davos_tamor score:1000
```

Variables / flags checked: `$id`, `$isPerson`

## Text shown

> "Greetings, we've been expecting you."
> OR
> "Mm. It's you. Here on business I presume?"
> OR
> "Ah, we heard you were nearby. Welcome."
> OR
> "How curious. You're a bit earlier than expected."
> OR
> "Hmm... A little later than last time. No matter."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`

## Player options

- **"Cut the comm link"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
SetShortcut cutCommLink "ESCAPE"
```
