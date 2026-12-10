# UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsense

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 227 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsense`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodD`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) (option: "Order Yimie's transfer to your custody")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodD
```

Variables / flags checked: `$option`

## Text shown

> After contemplating for a moment, you tell her that such a hassle isn’t really necessary. Before she can raise a question, you have already left the bar. Within an hour, you and your security team arrive at the holding facility.

## Images shown

- Illustration `city_from_above` (vanilla/other illustration id)

## Player options

- **"Proceed to the holding facility"** (`UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodDCont`)
  - Leads to: [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont.md)
  - Availability: always shown

## Full script

```
ShowImageVisual city_from_above
```
