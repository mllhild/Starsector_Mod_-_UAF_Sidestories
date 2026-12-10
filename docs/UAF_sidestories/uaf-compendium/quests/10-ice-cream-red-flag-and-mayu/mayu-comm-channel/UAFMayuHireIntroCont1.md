# UAFMayuHireIntroCont1

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1305 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireIntroCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuAnswerCont1`.
- **Reached from:**
  - [UAFMayuHireIntroCont](UAFMayuHireIntroCont.md) (option: ""Aren't you a researcher?" (discourage her)")

## Conditions and variables checked

```
$option == UAFmayuAnswerCont1
!$global.MayuHiredIntro
```

Variables / flags checked: `$global.MayuHiredIntro`, `$option`

## Text shown

> "True, but danger is part of the deal, is it not?" Her smile remains, but her eyes are sharp. No doubt she's caught on to your suspicion.
>
> "Besides," she adds, her tone deceptively casual, "...orders are orders. Wouldn't want to go against the will of the Federation, now would we?"

## Images shown

_No image change._

## Player options

- **""But the Federation wouldn't endanger such a talent." (keep discouraging her)"** (`UAFmayuAnswerCont2`)
  - Leads to: [UAFMayuHireIntroCont2](UAFMayuHireIntroCont2.md)
  - Availability: always shown

## Full script

```
(empty)
```
