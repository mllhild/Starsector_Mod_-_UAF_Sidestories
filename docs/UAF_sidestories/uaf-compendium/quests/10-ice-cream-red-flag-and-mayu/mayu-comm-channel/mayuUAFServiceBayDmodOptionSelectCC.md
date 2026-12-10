# mayuUAFServiceBayDmodOptionSelectCC

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1359 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayDmodOptionSelectCC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSpaymentMethodDmodCC`.
- **Reached from:**
  - [mayuUAFServiceBayDmodOptionSelector](mayuUAFServiceBayDmodOptionSelector.md) (option: "Spend Confectionary Coins to remove D-mod")

## Conditions and variables checked

```
$option == uaf_OWSpaymentMethodDmodCC
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Proceed"** (`uaf_OWSproceedDmodPaymentMethodCC`)
  - Leads to: [mayuUAFServiceBayDmodOptionCCSelectProceed](mayuUAFServiceBayDmodOptionCCSelectProceed.md)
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
SetOptionColor uaf_OWSproceedDmodPaymentMethodCC good
UAFOrbitalWorksService UAFshowPickerDialogDMODCCOption
```
