# UAFNiaAskAccessLv2BakerySign

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 817 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2BakerySign`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskBakeryAccessSign`.
- **Reached from:**
  - [UAFNiaAskAccessLv2BakeryResponse](UAFNiaAskAccessLv2BakeryResponse.md) (option: "Sign the papers right away")

## Conditions and variables checked

```
$option == UAFAskBakeryAccessSign
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$global.uaf_bakery_permit = true
```

## Text shown

> "Alright, good, you are now officially registered, don't forget to bring me your homemade choco lava from time to time" She chuckles as she says it jokingly.

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
$global.uaf_bakery_permit = true
FireAll PopulateOptions
ShowPersonVisual
```
