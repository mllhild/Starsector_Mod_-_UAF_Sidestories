# mayuUAFServiceBaySmodOptionSelectCC

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1335 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBaySmodOptionSelectCC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSpaymentMethodSmodCC`.
- **Reached from:**
  - [mayuUAFServiceBaySmodOptionSelector](mayuUAFServiceBaySmodOptionSelector.md) (option: "Spend Confectionary Coins to remove S-mod")

## Conditions and variables checked

```
$option == uaf_OWSpaymentMethodSmodCC
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Proceed"** (`uaf_OWSproceedSmodPaymentMethodCC`)
  - Leads to: [mayuUAFServiceBaySmodOptionCCSelectProceed](mayuUAFServiceBaySmodOptionCCSelectProceed.md)
  - Availability: always shown
- **"Select another ship"** (`UAFRemoverOptionSmod`)
  - Leads to: [mayuUAFServiceBaySmodOptionSelector](mayuUAFServiceBaySmodOptionSelector.md)
  - Availability:
    - set disabled by [mayuSmodService_disableOptionNoSmod](mayuSmodService_disableOptionNoSmod.md) when `!UAFOrbitalWorksService UAFhasValidSmodShips`
    - tooltip: "Your fleet doesn't have any S-mod."
- **""Sorry, I changed my mind.""** (`UAFRemoverOptionESC`)
  - Leads to: [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md)
  - Availability: always shown

## Full script

```
SetOptionColor uaf_OWSproceedSmodPaymentMethodCC good
UAFOrbitalWorksService UAFshowPickerDialogSMODCCOption
```
