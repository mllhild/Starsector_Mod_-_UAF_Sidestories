# UAFSophiaEncounter

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1566 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSophiaEncounter`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `marketVisitBar`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$faction.id == uaf
$option == marketVisitBar
$global.uaf_sophia_init == true
$global.uaf_spoken_with_sophia == false
```

Variables / flags checked: `$faction.id`, `$global.uaf_sophia_init`, `$global.uaf_spoken_with_sophia`, `$option`

Variables / flags set:

```
$global.uaf_spoken_with_sophia = true
```

## Text shown

Extra text added by script:

```
AddText "You enter the drinking den, its jovial atmosphere filled with the scent of alcohol."
AddText "You seat yourself and are about to order a drink from the barkeep, when someone seats herself right next to you."
AddText "Silver lockes and golden eyes accentuate her unique confidence. Ordering two of the strongest drinks, both for her and you."
```

## Images shown

_No image change._

## Player options

- **"Accept her drink"** (`uaf_sophia_drink_accept`)
  - Leads to: [UAFSophiaAcceptOffer](UAFSophiaAcceptOffer.md)
  - Availability: always shown
- **"Refuse"** (`uaf_sophia_drink_refuse`)
  - Leads to: [UAfSophiaEndOfEncounter1](UAfSophiaEndOfEncounter1.md)
  - Availability: always shown

Also runs: `FireBest BarShuttleDownPrintDesc`

## Full script

```
FireBest BarShuttleDownPrintDesc
BarCMD playAmbience
AddText "You enter the drinking den, its jovial atmosphere filled with the scent of alcohol."
AddText "You seat yourself and are about to order a drink from the barkeep, when someone seats herself right next to you."
AddText "Silver lockes and golden eyes accentuate her unique confidence. Ordering two of the strongest drinks, both for her and you."
$global.uaf_spoken_with_sophia = true
```
