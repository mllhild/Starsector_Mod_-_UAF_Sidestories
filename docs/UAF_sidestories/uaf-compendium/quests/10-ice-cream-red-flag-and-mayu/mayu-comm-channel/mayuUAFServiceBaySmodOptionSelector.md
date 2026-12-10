# mayuUAFServiceBaySmodOptionSelector

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1333 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBaySmodOptionSelector`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRemoverOptionSmod`.
- **Reached from:**
  - [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md) (option: "Select a ship for S-mod removal")
  - [mayuUAFServiceBaySmodOptionSelectKC](mayuUAFServiceBaySmodOptionSelectKC.md) (option: "Select another ship")
  - [mayuUAFServiceBaySmodOptionSelectCC](mayuUAFServiceBaySmodOptionSelectCC.md) (option: "Select another ship")
  - [mayuUAFServiceBaySmodOptionKCSelectProceed](mayuUAFServiceBaySmodOptionKCSelectProceed.md) (option: "Select another ship")
  - [mayuUAFServiceBaySmodOptionCCSelectProceed](mayuUAFServiceBaySmodOptionCCSelectProceed.md) (option: "Select another ship")
  - [mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection](mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection.md) (option: "Select another ship")

## Conditions and variables checked

```
$option == UAFRemoverOptionSmod
```

Variables / flags checked: `$option`

## Text shown

> Select your preferred payment method for this service.

## Images shown

- Sound/music: `UAFScenePlayBGM mei_yu_services_smod_theme`

## Player options

- **"Spend Keycard to remove S-mod"** (`uaf_OWSpaymentMethodSmodKC`)
  - Leads to: [mayuUAFServiceBaySmodOptionSelectKC](mayuUAFServiceBaySmodOptionSelectKC.md)
  - Availability:
    - set disabled by [mayuSmodService_disableOptionNoGreenKeycard](mayuSmodService_disableOptionNoGreenKeycard.md) when `UAFOrbitalWorksService playerHasGreenKeycard`
    - tooltip: "You need at least one Exclusive Access Key Card (Green) for this service."
    - tooltip: "Use Green Keycard for this transaction."
- **"Spend Confectionary Coins to remove S-mod"** (`uaf_OWSpaymentMethodSmodCC`)
  - Leads to: [mayuUAFServiceBaySmodOptionSelectCC](mayuUAFServiceBaySmodOptionSelectCC.md)
  - Availability:
    - tooltip: "Spend Confectionary Coins for this transaction."
- **"Return"** (`UAFRemoverOptionESC`)
  - Leads to: [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md)
  - Availability: always shown

Also runs: `FireBest UAFDisableIfPlayerHasNoGreenKeycardSMOD` → [mayuSmodService_disableOptionNoGreenKeycard](mayuSmodService_disableOptionNoGreenKeycard.md)

## Full script

```
UAFScenePlayBGM mei_yu_services_smod_theme
SetTooltip uaf_OWSpaymentMethodSmodKC "Use Green Keycard for this transaction."
SetTooltip uaf_OWSpaymentMethodSmodCC "Spend Confectionary Coins for this transaction."
FireBest UAFDisableIfPlayerHasNoGreenKeycardSMOD
```
