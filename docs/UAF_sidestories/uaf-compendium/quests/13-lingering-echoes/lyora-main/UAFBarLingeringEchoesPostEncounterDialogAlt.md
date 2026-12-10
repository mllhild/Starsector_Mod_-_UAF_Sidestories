# UAFBarLingeringEchoesPostEncounterDialogAlt

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1644 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesPostEncounterDialogAlt`

## How it starts / trigger

- **Trigger:** `UAFLingeringEchoes_AnomalyPostEncounterAlt`
- Fired by the game or the mod's Java code whenever `UAFLingeringEchoes_AnomalyPostEncounterAlt` runs and the conditions below are true.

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

> Despite their valiant efforts, the squadron suffers significant losses and is forced to retreat. You prioritize securing the escape pods. Thankfully, one of them contains the commodore and her surviving crew. After you salvage what you can from your failure, you give the order to return to New Aurora before things get worse.

## Images shown

- Portrait of `uaf_commodore_lyora`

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
AdjustRepPerson uaf_commodore_lyora HOSTILE -3
```
