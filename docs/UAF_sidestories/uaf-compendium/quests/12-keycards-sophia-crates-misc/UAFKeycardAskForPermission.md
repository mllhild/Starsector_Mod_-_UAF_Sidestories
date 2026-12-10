# UAFKeycardAskForPermission

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1561 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFKeycardAskForPermission`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_keycard_ask`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$option == UAF_keycard_ask
```

Variables / flags checked: `$option`

## Text shown

> "Ah, interested in checking out the trade hub? I would happily upgrade your clearance level to freelance military and provide you with your license on-site for a mere 200,000 Domain Credits!" She pulled out a blank card from her breast pocket and showed it to you. "I understand that the price might be a bit too high but it would be the last time you'll ever get to use your bottomless wallet while you're in the zone, starfarer-san. The trade hub uses a special currency to keep the economy somewhat stable."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
UAFKeycardPermission
SetTextHighlights "200,000 Domain Credits"
```
