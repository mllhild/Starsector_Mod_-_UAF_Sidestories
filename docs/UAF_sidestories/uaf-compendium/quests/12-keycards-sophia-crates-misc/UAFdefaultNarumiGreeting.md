# UAFdefaultNarumiGreeting

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1555 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFdefaultNarumiGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_keycard_lady
```

Variables / flags checked: `$id`, `$isPerson`

## Text shown

> "Greetings, starfarer. Might you be interested in this group discount for the new resort on Nuruversia? I hear it’s quite a lively location. Massage parlors, dance clubs, and fitness centers are just some of the amenities located there." She scrolls through a holopad for you, highlighting all sorts of aquatic and outdoor activities.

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
