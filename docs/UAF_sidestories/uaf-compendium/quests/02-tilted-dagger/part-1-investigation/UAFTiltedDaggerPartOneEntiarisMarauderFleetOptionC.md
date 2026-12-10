# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 93 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionC`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md) (option: "Break off the search attempt and come back later")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartOnePirateFleetMainOptionC = true
```

## Text shown

> You'd rather not deal with the pirates at this time. You pull away, as do the pirates. However, as they make their getaway, they obliterate what’s left of the Resolution, then hightail it back to Entiaris. You curse your luck. Even if you catch them on Entiaris, whatever they had will probably be sold off within moments of landing, and their scuttling of the UAFS Resolution means there is nothing left to salvage.
>
> A ping on your TriPad shows a system news headline reporting a pilot has been arrested for treason. With no evidence to the contrary or effective eyewitnesses, there is nothing you can do for Yimie.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionCCont`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionCCont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionCCont.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors bad
SetTextHighlights "A ping on your TriPad shows a system news headline reporting a pilot has been arrested for treason. With no evidence to the contrary or effective eyewitnesses, there is nothing you can do for Yimie."
$global.UAFTiltedDaggerPartOnePirateFleetMainOptionC = true
#MakeOtherFleetNonHostile true
MakeOtherFleetGoAway true
```
