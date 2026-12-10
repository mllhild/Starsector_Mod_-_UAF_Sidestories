# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 90 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateE`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (option: ""I have no time for negotiations. Move aside, unless you wish for Kanta to hear about this."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateE
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation = true
```

## Text shown

> The leader squints, then their eyes widen as they realize who you are. "M-My apologies. We'll be on our way." You know for a fact that Kanta's Protection doesn't actually apply in this case, but thankfully most pirates aren’t that bright.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateECont`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoECont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoECont.md)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation = true
#UAFVN SpendStoryPoints 1
#PlayCustomSFX SFXStoryPointsSpent
SetTextHighlights "Kanta's Protection"
MakeOtherFleetNonHostile true
MakeOtherFleetGoAway true
```
