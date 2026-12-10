# UAFNiaAskAccessStart

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 793 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AskAccessOptions`.
- **Reached from:**
  - [UAFNiaAskAccessISInd](UAFNiaAskAccessISInd.md) (option: "Ask about UAF Access")

## Conditions and variables checked

```
$option == AskAccessOptions
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll AskAccessOptions` → [UAFNiaAskAccessCancel](UAFNiaAskAccessCancel.md), [UAFNiaAskAccessLv1](UAFNiaAskAccessLv1.md), [UAFNiaAskAccessLv2](UAFNiaAskAccessLv2.md), [UAFNiaAskAccessLv2Bakery](UAFNiaAskAccessLv2Bakery.md), [UAFNiaAskAccessLv3](UAFNiaAskAccessLv3.md), [UAFNiaAskAccessOmniscan](UAFNiaAskAccessOmniscan.md)

## Full script

```
FireAll AskAccessOptions
```
