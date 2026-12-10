# UAFdefaultMayuLeave

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1297 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFdefaultMayuLeave`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `MayuCutCommLink`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$option == MayuCutCommLink
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

- `ShowDefaultVisual`
- Sound/music: `UAFPlayDefaultMusic`
- Sound/music: `UAFModularSFXPlayer uaf_orbitalworks_menu_close`

## Player options

_No options of its own._

## Full script

```
ShowDefaultVisual
UAFPlayDefaultMusic
UAFModularSFXPlayer uaf_orbitalworks_menu_close
EndConversation
```
