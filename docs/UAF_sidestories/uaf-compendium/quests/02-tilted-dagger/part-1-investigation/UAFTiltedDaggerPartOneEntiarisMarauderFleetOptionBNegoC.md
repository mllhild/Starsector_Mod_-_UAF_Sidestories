# UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 87 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateC`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) (option: "750,000 credits for both the ship and the crew")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation = true
```

## Text shown

> The pirate lets out a whistle. "Gotta be our biggest payday! Pleasure running into you, captain. We'll make ourselves scarce and leave you to your purchase. Do hope we run into each other again soon."

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_intel_log_update`

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateCCont`)
  - Leads to: [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoCCont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoCCont.md)
  - Availability: always shown

## Full script

```
$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation = true
AddCredits -750000
AddCommodity crew 850
UAFModularSFXPlayer ui_intel_log_update
MakeOtherFleetNonHostile true
MakeOtherFleetGoAway true
```
