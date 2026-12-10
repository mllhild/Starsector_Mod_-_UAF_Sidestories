# UAFNiaAskAccessLv2BakeryCancel

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 818 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2BakeryCancel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskBakeryAccessCancel`.
- **Reached from:**
  - [UAFNiaAskAccessLv2BakeryResponse](UAFNiaAskAccessLv2BakeryResponse.md) (option: "Nevermind, I changed my mind.")

## Conditions and variables checked

```
$option == UAFAskBakeryAccessCancel
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "That's fine, come back to me if you changed your mind later."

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
