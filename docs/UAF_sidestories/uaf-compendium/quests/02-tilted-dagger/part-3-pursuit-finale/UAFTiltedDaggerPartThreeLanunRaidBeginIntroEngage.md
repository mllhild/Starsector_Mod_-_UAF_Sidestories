# UAFTiltedDaggerPartThreeLanunRaidBeginIntroEngage

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 366 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidBeginIntroEngage`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThreeLanunPatherEncounterEngage`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidBeginIntroCommLink](UAFTiltedDaggerPartThreeLanunRaidBeginIntroCommLink.md) (option: ""You will go down today."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThreeLanunPatherEncounterEngage
```

Variables / flags checked: `$option`

## Text shown

> You've arrived just in time! Hunt them down and make sure they cannot escape.

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
UAFTiltedDaggerPartThreeCMD EngageLuddicPathBossFleet
```
