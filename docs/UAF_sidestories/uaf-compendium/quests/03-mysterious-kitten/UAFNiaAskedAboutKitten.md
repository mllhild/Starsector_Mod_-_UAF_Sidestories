# UAFNiaAskedAboutKitten

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 476 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskedAboutKitten`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFKittenAsk`.
- **Reached from:**
  - [UAFPlayerSawKitten](UAFPlayerSawKitten.md) (option: ""Is that what I think it is?!"")

## Conditions and variables checked

```
$option == UAFKittenAsk
```

Variables / flags checked: `$option`

Variables / flags set:

```
$niaContact = true
$player.sawNiaKittenAlready = true
```

## Text shown

Extra text added by script:

```
AddText "\"Oh my! Inna, stop being so adventurous will you?!\""
AddTextSmall "\"Nya!!\"" highlight
AddText "Reputation Increased with Administrator"
```

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
AddText "\"Oh my! Inna, stop being so adventurous will you?!\""
AddTextSmall "\"Nya!!\"" highlight

AddText "Reputation Increased with Administrator"

AdjustRepActivePerson NEUTRAL 5
FireAll PopulateOptions
UAFAddContactv2 uaf_niaauroria
$niaContact = true
$player.sawNiaKittenAlready = true
```
