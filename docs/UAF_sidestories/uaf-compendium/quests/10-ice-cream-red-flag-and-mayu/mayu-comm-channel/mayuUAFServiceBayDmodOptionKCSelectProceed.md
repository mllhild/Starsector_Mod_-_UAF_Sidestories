# mayuUAFServiceBayDmodOptionKCSelectProceed

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1362 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayDmodOptionKCSelectProceed`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSproceedDmodPaymentMethodKC`.
- **Reached from:**
  - [mayuUAFServiceBayDmodOptionSelectKC](mayuUAFServiceBayDmodOptionSelectKC.md) (option: "Proceed")

## Conditions and variables checked

```
$option == uaf_OWSproceedDmodPaymentMethodKC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$OrangeKeyCardReqDMODRemoval = 1 0
```

## Text shown

> "Please make sure you picked the right ship. Once you confirmed everything, you cannot undo this process."
> OR
> "Are you sure about this ship? You are unable to undo the changes after you proceed."
> OR
> "I see you selected that ship. Proceeding further will remove its D-mod completely."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Confirm"** (`uaf_OWSconfirmDmodKC`)
  - Leads to: [mayuUAFServiceBayDmodOptionKCSelectRemover](mayuUAFServiceBayDmodOptionKCSelectRemover.md)
  - Availability:
    - tooltip: "Remove the D-mod(s)."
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
UAFOrbitalWorksService setConfirmationOptionUAFOWDMODKC
SetOptionColor uaf_OWSconfirmDmodKC good
SetTooltip uaf_OWSconfirmDmodKC "Remove the D-mod(s)."
$OrangeKeyCardReqDMODRemoval = 1 0
ShowResCost uaf_keycard_orange $OrangeKeyCardReqDMODRemoval true
```
