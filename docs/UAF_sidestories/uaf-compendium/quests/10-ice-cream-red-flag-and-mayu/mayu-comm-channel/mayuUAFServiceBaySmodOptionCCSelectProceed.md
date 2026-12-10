# mayuUAFServiceBaySmodOptionCCSelectProceed

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1340 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBaySmodOptionCCSelectProceed`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSproceedSmodPaymentMethodCC`.
- **Reached from:**
  - [mayuUAFServiceBaySmodOptionSelectCC](mayuUAFServiceBaySmodOptionSelectCC.md) (option: "Proceed")

## Conditions and variables checked

```
$option == uaf_OWSproceedSmodPaymentMethodCC
```

Variables / flags checked: `$option`

## Text shown

> "Please make sure you picked the right ship. Once you confirmed everything, you cannot undo this process."
> OR
> "Are you sure about this ship? You are unable to undo the changes after you proceed."
> OR
> "I see you selected that ship. Proceeding further will remove its S-mods completely."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Confirm"** (`uaf_OWSconfirmSmodCC`)
  - Leads to: [mayuUAFServiceBaySmodOptionCCSelectRemover](mayuUAFServiceBaySmodOptionCCSelectRemover.md)
  - Availability:
    - tooltip: "Remove the S-mod(s)."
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
UAFOrbitalWorksService setConfirmationOptionUAFOWSMODCC
SetOptionColor uaf_OWSconfirmSmodCC good
SetTooltip uaf_OWSconfirmSmodCC "Remove the S-mod(s)."
```
