# UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1012 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont
```

Variables / flags checked: `$option`

## Text shown

> "I would like to offer you the Vice Admiral’s services. Take her into your fleet, let her watch your back. You can never be too careful on this side of the sector." Alexandra knocks back the drink before pouring another one. "No one can hear you scream in the void." Alexandra glances at Persephone before approaching you.
>
> "$playerName, come over this way for a moment." Alexandra pulls you aside, out of the Vice Admiral’s earshot. Handing you your drink of choice, she gives an honest expression.

## Images shown

- Second portrait `uaf_capt_persephone`
- Sound/music: `UAFScenePlayBGM persephone_theme`

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont1`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1.md)
  - Availability: always shown

## Full script

```
ShowSecondPerson uaf_capt_persephone
UAFScenePlayBGM persephone_theme
```
