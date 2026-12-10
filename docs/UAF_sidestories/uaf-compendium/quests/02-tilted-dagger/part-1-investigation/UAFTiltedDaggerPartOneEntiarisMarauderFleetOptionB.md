# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 68 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionB`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md) (option: "Attempt to negotiate a deal")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartOnePirateFleetMainOptionB = true
```

## Text shown

> As much as you want to blast these pirate scum you need both the wreck and whatever they’ve found intact. Their leader laughs, "That junk is that important to you that you’re willing to negotiate!?"
>
> The deals they offer are highway robbery, but it's the safest way to get what you need.

## Images shown

_No image change._

## Player options

- **"500,000 credits for the wreck of the ship"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateA`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoA](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoA.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded.md) when `$player.credits <= 500000`
    - tooltip: "Insufficient amount of credits."
- **"250,000 credits for the crew"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateB`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoB.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded.md) when `$player.credits <= 249999`
    - tooltip: "Insufficient amount of credits."
- **"750,000 credits for both the ship and the crew"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateC`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded.md) when `$player.credits <= 700000`
    - tooltip: "Insufficient amount of credits."
- **"Too expensive, just kill them"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionA`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA.md)
  - Availability: always shown
- **""I have no time for negotiations. Move aside, unless you wish for Kanta to hear about this.""** (`UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateE`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded.md) when `!$player.kantaProtection`
    - costs 1 story point(s) (set by [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md))
    - tooltip: "You need Kanta's Protection for this option."

Also runs: `FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateADisableCredits` → [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded.md), `FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateBDisableCredits` → [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded.md), `FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateCDisableCredits` → [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded.md), `FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateEDisableKantaProt` → [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded.md)

## Full script

```
$global.UAFTiltedDaggerPartOnePirateFleetMainOptionB = true
#Option A - 500,000 credits
FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateADisableCredits
#Option B - 250,000 credits
FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateBDisableCredits
#Option C - 700,000 credits
FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateCDisableCredits
#Option E - Kanta's Protection and 2 SP points
SetStoryOption UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateE 1  UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateE general "Impose your Kanta's Protection."
#FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateEDisableSP
FireBest UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateEDisableKantaProt

#SetOptionColor UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateE "159,233,125,255"
```
