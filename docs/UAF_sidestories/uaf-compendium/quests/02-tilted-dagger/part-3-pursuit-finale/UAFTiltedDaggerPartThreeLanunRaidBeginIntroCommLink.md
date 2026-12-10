# UAFTiltedDaggerPartThreeLanunRaidBeginIntroCommLink

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 365 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidBeginIntroCommLink`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThreeLanunPatherEncounterOpenComm`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidBeginIntro](UAFTiltedDaggerPartThreeLanunRaidBeginIntro.md) (option: "Open the comm link")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThreeLanunPatherEncounterOpenComm
```

Variables / flags checked: `$option`

## Text shown

> "Heathen, your efforts to halt the will of Ludd cannot be ignored. Your assistance to those that would conspire with and harbor those soulless abominations is abhorrent and vile. Truly, Ludd tests us in excruciating ways. We shall keep our faith, foul heathen, and take peace in your demise!"

## Images shown

- Portrait of `uaf_random_tilted_traitor`

## Player options

- **""You will go down today.""** (`UAFTiltedDaggerPartThreeLanunPatherEncounterEngage`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidBeginIntroEngage](UAFTiltedDaggerPartThreeLanunRaidBeginIntroEngage.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_random_tilted_traitor
```
