# UAFNiaAskedAboutKittenAgain

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 477 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskedAboutKittenAgain`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFKittenAskAgain`.
- **Reached from:**
  - [UAFPlayerSawKittenAgain](UAFPlayerSawKittenAgain.md) (option: ""I can see her being adventurous again.."")

## Conditions and variables checked

```
$option == UAFKittenAskAgain
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "\"Yeah, inna is always adventurous after she eats.\" the woman chuckles."
AddTextSmall "\"Nya!\"" highlight
AddText "Reputation Increased with Administrator"
```

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
AddText "\"Yeah, inna is always adventurous after she eats.\" the woman chuckles."
AddTextSmall "\"Nya!\"" highlight

AddText "Reputation Increased with Administrator"

AdjustRepActivePerson NEUTRAL 1
FireAll PopulateOptions
```
