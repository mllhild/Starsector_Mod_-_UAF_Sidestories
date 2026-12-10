# UAFBarLingeringEchoesPreEncounterDialogEnd

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1639 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesPreEncounterDialogEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoes_PreBattleDialogContinue3`.
- **Reached from:**
  - [UAFBarLingeringEchoesPreEncounterDialogCont2](UAFBarLingeringEchoesPreEncounterDialogCont2.md) (option: ""Maybe it's the survivors?"")

## Conditions and variables checked

```
$option == UAFLingeringEchoes_PreBattleDialogContinue3
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated = true
```

## Text shown

> "That can't be right. The ship signatures are unique to the UAFS Mamiya and its escorts, and their wrecks have been drifting here for the past few days. How these unknown contacts are bearing the same signature..." Lyora places her hand on her chin as she tries to make sense of the situation. A loud blaring noise is heard on the commodore's bridge.
>
> "Captain! The unknown fleet is moving fast towards our location! I don't know what's gonna' happen, but you'd better be ready to back me up!"

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_uaf_warning_sound`

## Player options

- **"Prepare your fleet for the possible hostile encounter"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlightColors bad
SetTextHighlights "A loud blaring noise is heard on the commodore's bridge"
UAFModularSFXPlayer ui_uaf_warning_sound
$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated = true
```
