# UAFNiaAskAccessLv3Response

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 822 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv3Response`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAuroriaAccess`.
- **Reached from:**
  - [UAFNiaAskAccessLv3](UAFNiaAskAccessLv3.md) (option: "Request the audience with the Monarch")

## Conditions and variables checked

```
$option == UAFAskAuroriaAccess
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "You want to have an audience with the queen?"
> The woman shakes her head in disbelief.
>
> "I mean, we do acknowledge your contribution, but still.."

## Images shown

_No image change._

## Player options

- **"Try to convince her"** (`UAFAskAuroriaAccess2`)
  - Leads to: [UAFNiaAskAccessLv3Response2](UAFNiaAskAccessLv3Response2.md), [UAFNiaAskAccessLv3Response2B](UAFNiaAskAccessLv3Response2B.md)
  - Availability:
    - costs 2 story point(s) (set by [UAFNiaAskAccessLv3ResponseB](UAFNiaAskAccessLv3ResponseB.md))
- **"Don't push it further"** (`UAFAskAuroriaAccessCancel`)
  - Leads to: [UAFNiaAskAccessLv3Cancel](UAFNiaAskAccessLv3Cancel.md)
  - Availability: always shown

## Full script

```
(empty)
```
