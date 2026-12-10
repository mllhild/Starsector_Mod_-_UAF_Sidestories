# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 65 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionA`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md) (option: "Meet the enemy head on")
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (option: "Too expensive, just kill them")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA = true
$entity.ignorePlayerCommRequests =  true
```

## Text shown

> The pirates immediately go on the offensive. Their vanguard flies haphazardly, eager to draw first blood.

## Images shown

_No image change._

## Player options

- **"Prepare for battle"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA = true
$entity.ignorePlayerCommRequests =  true
```
