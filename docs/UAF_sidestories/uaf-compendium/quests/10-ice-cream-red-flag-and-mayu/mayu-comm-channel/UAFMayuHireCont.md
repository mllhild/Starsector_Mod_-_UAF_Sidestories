# UAFMayuHireCont

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1312 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuHireYesCont`.
- **Reached from:**
  - [UAFMayuHired](UAFMayuHired.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFmayuHireYesCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.MayuHired = true
```

## Text shown

> Moments later, word arrives: Mei Yu is on her way to the bridge. You clear her with guards, not wanting to be responsible for a dead Auroran researcher.
>
> "Greetings, captain!" She arrives like a whirlwind of energy, that familiar gentle smile that seems to have learned a secret. "I'm looking forward to working with you. Oh, and one more thing—"
>
> "If you have spare time, feel free to visit Nova Drive Yards in Aoi System. I can provide you special services for your starships!"

Extra text added by script:

```
AddTextSmall "You successfully recruited $name to join your crew." good
```

## Images shown

_No image change._

## Player options

- **""Looking forward to having you aboard. Welcome to the crew...""** (`UAFmayuHireYesCont1`)
  - Leads to: [UAFMayuHireCont1](UAFMayuHireCont1.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Nova Drive Yards"
AddTextSmall "You successfully recruited $name to join your crew." good
UAFAddOfficer uaf_mayu
$player.metUAFMeiyu
$global.MayuHired = true
```
