# UAFRoboQueen_turnInResponseDefault

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1545 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueen_turnInResponseDefault`

## How it starts / trigger

- **Trigger:** `NeukoCoreExchanged`
- Fired by the game or the mod's Java code whenever `NeukoCoreExchanged` runs and the conditions below are true.

## Conditions and variables checked

_None (always matches its trigger)._

## Text shown

> "Transaction complete. Take a good care of those Neuko Cores, starfarer."

## Images shown

- Sound/music: `UAFModularSFXPlayer uaf_orbitalworks_dmod_removal_success`
- Sound/music: `PlayCustomSFX SFXStoryPointsSpent`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
UAFModularSFXPlayer uaf_orbitalworks_dmod_removal_success
PlayCustomSFX SFXStoryPointsSpent
FireAll PopulateOptions
```
