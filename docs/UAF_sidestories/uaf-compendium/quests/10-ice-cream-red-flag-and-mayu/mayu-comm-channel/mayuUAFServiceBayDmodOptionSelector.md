# mayuUAFServiceBayDmodOptionSelector

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1357 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayDmodOptionSelector`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRemoverOptionDmod`.
- **Reached from:**
  - [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md) (option: "Select a ship for D-mod removal")
  - [mayuUAFServiceBayDmodOptionSelectKC](mayuUAFServiceBayDmodOptionSelectKC.md) (option: "Select another ship")
  - [mayuUAFServiceBayDmodOptionSelectCC](mayuUAFServiceBayDmodOptionSelectCC.md) (option: "Select another ship")
  - [mayuUAFServiceBayDmodOptionKCSelectProceed](mayuUAFServiceBayDmodOptionKCSelectProceed.md) (option: "Select another ship")
  - [mayuUAFServiceBayDmodOptionCCSelectProceed](mayuUAFServiceBayDmodOptionCCSelectProceed.md) (option: "Select another ship")
  - [mayuUAFServiceBayDmodOptionSelectProceedCancelShipSelection](mayuUAFServiceBayDmodOptionSelectProceedCancelShipSelection.md) (option: "Select another ship")

## Conditions and variables checked

```
$option == UAFRemoverOptionDmod
```

Variables / flags checked: `$option`

## Text shown

> Select your preferred payment method for this service.

## Images shown

- Sound/music: `UAFScenePlayBGM mei_yu_services_dmod_theme`

## Player options

- **"Spend Keycard to remove D-mod"** (`uaf_OWSpaymentMethodDmodKC`)
  - Leads to: [mayuUAFServiceBayDmodOptionSelectKC](mayuUAFServiceBayDmodOptionSelectKC.md)
  - Availability:
    - set disabled by [mayuDmodService_disableOptionNoOrangeKeycard](mayuDmodService_disableOptionNoOrangeKeycard.md) when `UAFOrbitalWorksService playerHasOrangeKeycard`
    - tooltip: "You need at least one Limited Access Key Card (Orange) for this service."
    - tooltip: "Use Orange Keycard for this transaction."
- **"Spend Confectionary Coins to remove D-mod"** (`uaf_OWSpaymentMethodDmodCC`)
  - Leads to: [mayuUAFServiceBayDmodOptionSelectCC](mayuUAFServiceBayDmodOptionSelectCC.md)
  - Availability:
    - tooltip: "Spend Confectionary Coins for this transaction."
- **"Return"** (`UAFRemoverOptionESC`)
  - Leads to: [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md)
  - Availability: always shown

Also runs: `FireBest UAFDisableIfPlayerHasNoOrangeKeycardDMOD` → [mayuDmodService_disableOptionNoOrangeKeycard](mayuDmodService_disableOptionNoOrangeKeycard.md)

## Full script

```
UAFScenePlayBGM mei_yu_services_dmod_theme
SetTooltip uaf_OWSpaymentMethodDmodKC "Use Orange Keycard for this transaction."
SetTooltip uaf_OWSpaymentMethodDmodCC "Spend Confectionary Coins for this transaction."
FireBest UAFDisableIfPlayerHasNoOrangeKeycardDMOD
```
