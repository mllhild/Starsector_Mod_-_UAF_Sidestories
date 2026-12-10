# UAFNiaAskAccessLv3Cancel

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 824 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv3Cancel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAuroriaAccessCancel`.
- **Reached from:**
  - [UAFNiaAskAccessLv3Response](UAFNiaAskAccessLv3Response.md) (option: "Don't push it further")
  - [UAFNiaAskAccessLv3ResponseB](UAFNiaAskAccessLv3ResponseB.md) (option: "Don't push it further")

## Conditions and variables checked

```
$option == UAFAskAuroriaAccessCancel
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

_No text._

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
ShowPersonVisual
```
