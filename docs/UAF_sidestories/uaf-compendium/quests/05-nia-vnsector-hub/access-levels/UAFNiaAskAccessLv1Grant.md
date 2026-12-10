# UAFNiaAskAccessLv1Grant

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 801 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv1Grant`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskStjarnaAccessDone`.
- **Reached from:**
  - [UAFNiaAskAccessLv1Response2](UAFNiaAskAccessLv1Response2.md) (option: "Say thank you and cut the comm link")
  - [UAFNiaAskAccessLv1ResponseB](UAFNiaAskAccessLv1ResponseB.md) (option: "Say thank you and cut the comm link")

## Conditions and variables checked

```
$option == UAFAskStjarnaAccessDone
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Anything else you need?"

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
UAFAccessLevel GrantAccess1
FireAll PopulateOptions
ShowPersonVisual
```
