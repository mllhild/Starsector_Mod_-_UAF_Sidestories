# UAFNiaAskAccessLv1Response2

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 800 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv1Response2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskStjarnaAccess2`.
- **Reached from:**
  - [UAFNiaAskAccessLv1Response](UAFNiaAskAccessLv1Response.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFAskStjarnaAccess2
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "However, you have proven to be useful and loyal, atleast from my observation." She sighs and think for a bit, before speaking to you again.
>
> "Alright, I'll grant it." She can be seen to be inputting something for a little while.
>
> "You now have the clearance to the Nur Processing Plant, please don't misuse our trust."

## Images shown

_No image change._

## Player options

- **"Say thank you and cut the comm link"** (`UAFAskStjarnaAccessDone`)
  - Leads to: [UAFNiaAskAccessLv1Grant](UAFNiaAskAccessLv1Grant.md)
  - Availability: always shown

## Full script

```
(empty)
```
