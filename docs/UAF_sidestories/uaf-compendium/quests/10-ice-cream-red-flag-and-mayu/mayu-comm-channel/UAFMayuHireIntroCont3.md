# UAFMayuHireIntroCont3

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1308 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireIntroCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuAnswerOptionHire`.
- **Reached from:**
  - [UAFMayuHireIntroCont2](UAFMayuHireIntroCont2.md) (option: "Open the file")
  - [UAFMayuHireSecondTime](UAFMayuHireSecondTime.md) (option: "Ask her skill set again")

## Conditions and variables checked

```
$option == UAFmayuAnswerOptionHire
```

Variables / flags checked: `$option`

## Text shown

> You study the file. Her skills are certainly undeniable. She meets your probing gaze with ease. Whatever questions you have, she answers succinctly, smoothly. Too smoothly, perhaps.
>
> "So," she says amusedly, her gaze pinning you in place, "Am I qualified? Or is this about something else?"

## Images shown

_No image change._

## Player options

- **""Sure... you can join my fleet." (Recruit her for 2 story points)"** (`UAFmayuHireYes`)
  - Leads to: [UAFMayuHired](UAFMayuHired.md)
  - Availability:
    - set disabled by [UAFMayuHireDisableifNeeded2SP](UAFMayuHireDisableifNeeded2SP.md) when `!UAFPlayerFleet checkStoryPoint 2; $id == uaf_mayu`
    - tooltip: "Not enough story points."
- **""Not now, I need time to think.""** (`UAFmayu_changeMind`)
  - Leads to: [UAFMayuHireChangeMind](UAFMayuHireChangeMind.md)
  - Availability: always shown

Also runs: `FireBest UAFDefaultMayuRecruitDisable2` → [UAFMayuHireDisableifNeeded2SP](UAFMayuHireDisableifNeeded2SP.md)

## Full script

```
UAFOfficerSpecial uaf_mayu
UAFOrbitalWorksService setConfirmationOptionMayuHire
FireBest UAFDefaultMayuRecruitDisable2
SetOptionColor UAFmayuHireYes "159,233,125,255"
```
