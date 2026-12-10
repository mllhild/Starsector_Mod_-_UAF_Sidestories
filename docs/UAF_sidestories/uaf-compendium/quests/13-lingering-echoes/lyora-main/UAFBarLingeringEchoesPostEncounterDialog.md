# UAFBarLingeringEchoesPostEncounterDialog

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1642 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesPostEncounterDialog`

## How it starts / trigger

- **Trigger:** `UAFLingeringEchoes_AnomalyPostEncounter`
- Fired by the game or the mod's Java code whenever `UAFLingeringEchoes_AnomalyPostEncounter` runs and the conditions below are true.

## Conditions and variables checked

```
!$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated
```

Variables / flags checked: `$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated`

Variables / flags set:

```
$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated = true
$global.UAFLingeringEchoes_ReturnToNewAurora = true
```

## Text shown

> "Attention, this is the UAFS Omega Lioness of the… *static* ... Squadron. We’ve… *static* losses.. a-.. are proceeding to ret-...back to home port… *static* .. repeat, we’re heading towards New Aurora!" The signals are scrambled but readable. At least they’re alive. For now, it's time to retreat and reorganize.

## Images shown

- Portrait of `uaf_commodore_lyora`
- Sound/music: `UAFModularSFXPlayer ui_uaf_radio_static`

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_commodore_lyora
$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated = true
$global.UAFLingeringEchoes_ReturnToNewAurora = true
Call $global.UAFLingeringEchoesMission updateStage
UAFLingeringEchoesCMD orderLyoraFleetReturnToAurora
UAFModularSFXPlayer ui_uaf_radio_static
```
