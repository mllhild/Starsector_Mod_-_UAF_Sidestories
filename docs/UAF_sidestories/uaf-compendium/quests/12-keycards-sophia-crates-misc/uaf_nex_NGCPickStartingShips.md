# uaf_nex_NGCPickStartingShips

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1494 · [back to chart](README.md)_

## Event name (rules.csv id)

`uaf_nex_NGCPickStartingShips`

## How it starts / trigger

- **Trigger:** `ExerelinNGCStep3`
- Fired by the game or the mod's Java code whenever `ExerelinNGCStep3` runs and the conditions below are true.

## Conditions and variables checked

```
$playerFaction == uaf
```

Variables / flags checked: `$playerFaction`

## Text shown

Extra text added by script:

```
AddText "Welcome to the United Aurora Federation, a hybrid-tech faction primarily focused on ballistic projectiles, missile weaponry and air power. Their ships are universally overgunned which can be either good or bad news depending on the player's choice and loadout. They are a standalone faction that utilizes their own ships and equipment as they are not native to the Starsector. Their main strength is in the ability to be strong together as a fleet and versatility of their naval air forces, their main weakness are ironically overgunned ships, the lack of highly advanced or general absence of beam weaponry. Most of their fighters have high survivability but the more advanced the type is, the slower the rate of them recovering from battle losses."
AddText "The UAF only wishes to be left alone in their little corner outside the Core Worlds region. They have no wish to interfere with the politics of the sector, but are not afraid or hesitant to defend themselves. The player would never face any enemies that wield their weaponry so long as it wasn't affected externally. Starting in UAF, you'll want to unlock more access to the faction via administrators, it is recommended to get on Administrator Nia Aurora good side in Vermilion Station, she will probably recommend and give you a greenlight access towards the other administrators on different worlds under Auroran control."
AddText "Please note that the mod is still under active development, things may change left and right but artstyle and goal will never change! we hope you enjoy your stay."
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText "Welcome to the United Aurora Federation, a hybrid-tech faction primarily focused on ballistic projectiles, missile weaponry and air power. Their ships are universally overgunned which can be either good or bad news depending on the player's choice and loadout. They are a standalone faction that utilizes their own ships and equipment as they are not native to the Starsector. Their main strength is in the ability to be strong together as a fleet and versatility of their naval air forces, their main weakness are ironically overgunned ships, the lack of highly advanced or general absence of beam weaponry. Most of their fighters have high survivability but the more advanced the type is, the slower the rate of them recovering from battle losses."

SetTextHighlights Their main strength is in the ability to be strong together as a fleet and versatility of their naval air forces, their main weakness are ironically overgunned ships, the lack of highly advanced or general absence of beam weaponry. Most of their fighters have high survivability but the more advanced the type is, the slower the rate of them recovering from battle losses

AddText "The UAF only wishes to be left alone in their little corner outside the Core Worlds region. They have no wish to interfere with the politics of the sector, but are not afraid or hesitant to defend themselves. The player would never face any enemies that wield their weaponry so long as it wasn't affected externally. Starting in UAF, you'll want to unlock more access to the faction via administrators, it is recommended to get on Administrator Nia Aurora good side in Vermilion Station, she will probably recommend and give you a greenlight access towards the other administrators on different worlds under Auroran control."

SetTextHighlightColors good hColor hColor hColor hColor hColor

SetTextHighlights UAF Administrator Nia Aurora Vermilion Station

AddText "Please note that the mod is still under active development, things may change left and right but artstyle and goal will never change! we hope you enjoy your stay."
```
