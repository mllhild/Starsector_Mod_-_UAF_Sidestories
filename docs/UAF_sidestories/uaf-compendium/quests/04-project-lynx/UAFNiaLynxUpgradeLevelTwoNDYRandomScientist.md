# UAFNiaLynxUpgradeLevelTwoNDYRandomScientist

_Quest line: Project Lynx upgrades and final mission · rules.csv row 628 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYRandomScientist`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_random_scientist_lynx
!$UAFRandomScientistFirstInteraction
```

Variables / flags checked: `$UAFRandomScientistFirstInteraction`, `$id`, `$isPerson`

## Text shown

> After a few seconds, the connection was successfully established.
>
> "This is $personName speaking, state your busine—wait a minute. Who are you? Why do you have my comms ID?" The lady looks is clearly alarmed at a stranger having her contact information.
> OR
> "Yes, hello. This is $personName speaking, who am I speaking with? Hang on... who the hell are you!?"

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
SetShortcut cutCommLinkPolite "ESCAPE"
```
