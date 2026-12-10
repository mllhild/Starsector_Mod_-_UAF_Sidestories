# UAFNiaAskAccessLv1Response

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 799 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv1Response`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskStjarnaAccess`.
- **Reached from:**
  - [UAFNiaAskAccessLv1](UAFNiaAskAccessLv1.md) (option: "Request the access of Nur Processing Plant")

## Conditions and variables checked

```
$option == UAFAskStjarnaAccess
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "So, you are telling me you want to have an access to the Nur Processing Plant? You are only recently being an ally of the Federation, I hope you understand that."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFAskStjarnaAccess2`)
  - Leads to: [UAFNiaAskAccessLv1Response2](UAFNiaAskAccessLv1Response2.md)
  - Availability: always shown

## Full script

```
(empty)
```
