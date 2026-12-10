# UAFNiaAskAccessLv2ResponseBDone

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 813 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2ResponseBDone`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAffiliateAccessDone`.
- **Reached from:**
  - [UAFNiaAskAccessLv2ResponseB2](UAFNiaAskAccessLv2ResponseB2.md) (option: "Say thank you and cut the comm link")

## Conditions and variables checked

```
$option == UAFAskAffiliateAccessDone
$id == uaf_niaauroria
$player.betrayedUAF
```

Variables / flags checked: `$id`, `$option`, `$player.betrayedUAF`

## Text shown

> "Anything else you need?"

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
