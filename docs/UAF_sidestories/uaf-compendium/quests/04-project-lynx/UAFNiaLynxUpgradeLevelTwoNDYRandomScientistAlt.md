# UAFNiaLynxUpgradeLevelTwoNDYRandomScientistAlt

_Quest line: Project Lynx upgrades and final mission · rules.csv row 629 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelTwoNDYRandomScientistAlt`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_random_scientist_lynx
$UAFRandomScientistFirstInteraction
```

Variables / flags checked: `$UAFRandomScientistFirstInteraction`, `$id`, `$isPerson`

## Text shown

> After a few seconds, the connection was successfully established.
>
> "This is $personName speaking. Oh, it's you."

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
