# mayuUAFServiceBayDmodOptionSelectKC

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1358 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayDmodOptionSelectKC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSpaymentMethodDmodKC`.
- **Reached from:**
  - [mayuUAFServiceBayDmodOptionSelector](mayuUAFServiceBayDmodOptionSelector.md) (option: "Spend Keycard to remove D-mod")

## Conditions and variables checked

```
$option == uaf_OWSpaymentMethodDmodKC
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Proceed"** (`uaf_OWSproceedDmodPaymentMethodKC`)
  - Leads to: [mayuUAFServiceBayDmodOptionKCSelectProceed](mayuUAFServiceBayDmodOptionKCSelectProceed.md)
  - Availability: always shown
- **"Select another ship"** (`UAFRemoverOptionDmod`)
  - Leads to: [mayuUAFServiceBayDmodOptionSelector](mayuUAFServiceBayDmodOptionSelector.md)
  - Availability:
    - set disabled by [mayuDmodService_disableOptionNoDmod](mayuDmodService_disableOptionNoDmod.md) when `!UAFOrbitalWorksService UAFhasValidDmodShips`
    - tooltip: "Your fleet doesn't have any D-mod."
- **""Sorry, I changed my mind.""** (`UAFRemoverOptionESC`)
  - Leads to: [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md)
  - Availability: always shown

## Full script

```
SetOptionColor uaf_OWSproceedDmodPaymentMethodKC good
UAFOrbitalWorksService UAFshowPickerDialogDMODKCOption
```
