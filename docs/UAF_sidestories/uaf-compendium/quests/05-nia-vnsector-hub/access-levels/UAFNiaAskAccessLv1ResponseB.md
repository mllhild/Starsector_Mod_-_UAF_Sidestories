# UAFNiaAskAccessLv1ResponseB

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 803 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv1ResponseB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskStjarnaAccess`.
- **Reached from:**
  - [UAFNiaAskAccessLv1](UAFNiaAskAccessLv1.md) (option: "Request the access of Nur Processing Plant")

## Conditions and variables checked

```
$option == UAFAskStjarnaAccess
$id == uaf_niaauroria
$player.betrayedUAF
```

Variables / flags checked: `$id`, `$option`, `$player.betrayedUAF`

## Text shown

> "I had to revoke your access since you were resigning your commission, but since you maintain your integrity to us, I'll give you another shot."
>
> A green notification appeared on your screen with a word
> "Access Granted"

## Images shown

_No image change._

## Player options

- **"Say thank you and cut the comm link"** (`UAFAskStjarnaAccessDone`)
  - Leads to: [UAFNiaAskAccessLv1Grant](UAFNiaAskAccessLv1Grant.md)
  - Availability: always shown

## Full script

```
UAFAccessLevel GrantAccess1
```
