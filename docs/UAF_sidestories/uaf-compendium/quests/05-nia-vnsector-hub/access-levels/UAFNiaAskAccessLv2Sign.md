# UAFNiaAskAccessLv2Sign

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 808 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2Sign`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAffiliateAccessSign`.
- **Reached from:**
  - [UAFNiaAskAccessLv2Response](UAFNiaAskAccessLv2Response.md) (option: "Sign the papers right away")

## Conditions and variables checked

```
$option == UAFAskAffiliateAccessSign
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Alright, good, you are now officially registered, don't forget to visit favonius to get your part every 3 months."

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
UAFAccessLevel GrantAccess2
FireAll PopulateOptions
ShowPersonVisual
```
