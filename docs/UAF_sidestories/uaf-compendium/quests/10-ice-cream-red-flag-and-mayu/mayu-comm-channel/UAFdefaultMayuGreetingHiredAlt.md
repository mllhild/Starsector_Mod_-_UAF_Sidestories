# UAFdefaultMayuGreetingHiredAlt

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1295 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFdefaultMayuGreetingHiredAlt`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
$id == uaf_mayu
$global.MayuHired
```

Variables / flags checked: `$global.MayuHired`, `$id`, `$isPerson`

## Text shown

> "Hello, captain $playerName. How may I help you?"
> OR
> "Captain $playerName, welcome to Nova Drive Yards. Our orbital works are ready for your starship needs."
> OR
> "Greetings, $playerName. If you need something from our orbital works, just say the word."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`
- Sound/music: `UAFScenePlayBGM mei_yu_theme`

## Player options

- **"Cut the comm link"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
UAFScenePlayBGM mei_yu_theme
FireAll PopulateOptions
SetShortcut cutCommLink "ESCAPE"
```
