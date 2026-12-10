# greetingUAFMimicFriendly

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1710 · [back to chart](README.md)_

## Event name (rules.csv id)

`greetingUAFMimicFriendly`

## How it starts / trigger

- **Trigger:** `OpenCommLink`
- Fired by the game or the mod's Java code whenever `OpenCommLink` runs and the conditions below are true.

## Conditions and variables checked

```
$faction.id == uaf_mimic
$faction.friendlyToPlayer
```

Variables / flags checked: `$faction.friendlyToPlayer`, `$faction.id`

Variables / flags set:

```
$menuState = fleetConvMain 0
```

## Text shown

> "▐▐????▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐?"

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
$menuState = fleetConvMain 0
FireAll PopulateOptions
```
