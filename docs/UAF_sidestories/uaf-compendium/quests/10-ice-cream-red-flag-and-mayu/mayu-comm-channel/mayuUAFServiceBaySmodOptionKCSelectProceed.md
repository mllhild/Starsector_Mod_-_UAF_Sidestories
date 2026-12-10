# mayuUAFServiceBaySmodOptionKCSelectProceed

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1338 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBaySmodOptionKCSelectProceed`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_OWSproceedSmodPaymentMethodKC`.
- **Reached from:**
  - [mayuUAFServiceBaySmodOptionSelectKC](mayuUAFServiceBaySmodOptionSelectKC.md) (option: "Proceed")

## Conditions and variables checked

```
$option == uaf_OWSproceedSmodPaymentMethodKC
```

Variables / flags checked: `$option`

Variables / flags set:

```
$GreenKeyCardReqSMODRemoval = 1 0
```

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

- **"Confirm"** (`uaf_OWSconfirmSmodKC`)
  - Leads to: [mayuUAFServiceBaySmodOptionKCSelectRemover](mayuUAFServiceBaySmodOptionKCSelectRemover.md)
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
UAFOrbitalWorksService setConfirmationOptionUAFOWSMODKC
SetOptionColor uaf_OWSconfirmSmodKC good
SetTooltip uaf_OWSconfirmSmodKC "Remove the S-mod(s)."
$GreenKeyCardReqSMODRemoval = 1 0
ShowResCost uaf_keycard_green $GreenKeyCardReqSMODRemoval true
```
