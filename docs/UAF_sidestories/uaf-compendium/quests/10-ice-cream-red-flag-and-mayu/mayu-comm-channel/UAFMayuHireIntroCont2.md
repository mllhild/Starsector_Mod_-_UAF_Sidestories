# UAFMayuHireIntroCont2

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1306 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireIntroCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuAnswerCont2`.
- **Reached from:**
  - [UAFMayuHireIntroCont1](UAFMayuHireIntroCont1.md) (option: ""But the Federation wouldn't endanger such a talent." (keep discouraging her)")

## Conditions and variables checked

```
$option == UAFmayuAnswerCont2
!$global.MayuHiredIntro
```

Variables / flags checked: `$global.MayuHiredIntro`, `$option`

Variables / flags set:

```
$global.MayuHiredIntro = true
```

## Text shown

> She blinks, looking surprised by your concern. Yet, before you can press further, she continues. "Appreciate the thought, but trust me, I've been a commander more times than you might think."
>
> "To dispel your doubts, I'm going to send you a comprehensive dossier about my combat qualifications." She taps her console and sends you a file.

## Images shown

_No image change._

## Player options

- **"Open the file"** (`UAFmayuAnswerOptionHire`)
  - Leads to: [UAFMayuHireIntroCont3](UAFMayuHireIntroCont3.md)
  - Availability: always shown

## Full script

```
$global.MayuHiredIntro = true
```
