# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 84 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateB`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (option: "250,000 credits for the crew")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateB
```

Variables / flags checked: `$option`

## Text shown

> "You've got yourself a deal." You hear a chime. A series of photos enters your TriPad displaying portraits of those held by the pirates. "Feel free to pick who will be delivered to your shuttle."
>
> Safely bringing what's left of the crew on board, you question them about their experiences, and more importantly, Commander Thompson. While many of them have crossed paths with Yimie, none of them can really vouch for her, and their collective testimonies do not help her case. By the time you finish your questioning, the pirates have already made off with the wreck, meaning searching it is no longer possible.

Extra text added by script:

```
AddTextSmall "The pirates have detonated the bombs planted around the wreckage." bad
```

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_intel_log_update`

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateBCont`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoBCont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoBCont.md)
  - Availability: always shown

## Full script

```
AddCredits -250000
AddCommodity crew 850
UAFModularSFXPlayer ui_intel_log_update
MakeOtherFleetNonHostile true
MakeOtherFleetGoAway true
UAFTiltedDaggerPartOneWreckageCMD ExplodeAndDespawnWreckage
AddTextSmall "The pirates have detonated the bombs planted around the wreckage." bad
```
