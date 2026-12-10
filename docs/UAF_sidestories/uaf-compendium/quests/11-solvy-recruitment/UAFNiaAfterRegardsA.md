# UAFNiaAfterRegardsA

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1486 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAfterRegardsA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaToldHi`.
- **Reached from:**
  - [UAFNiaAfterRegards](UAFNiaAfterRegards.md) (option: "I've met Solvernia and sent your regards to her")

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == UAFNiaToldHi
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Oh you did? Did she say anything to you? She's been doing fine, right?" For a moment, the administrator sounds less stern and more mother-like as you are talking about her daughter aboard the flagship.

## Images shown

_No image change._

## Player options

- **"She seemed to be doing fine."** (`UAFNiaToldHiNormal`)
  - Leads to: [UAFNiaAfterRegardsA1](UAFNiaAfterRegardsA1.md)
  - Availability: always shown
- **"She was looking flustered."** (`UAFNiaToldHiSpill`)
  - Leads to: [UAFNiaAfterRegardsA2](UAFNiaAfterRegardsA2.md)
  - Availability: always shown
- **"She is beautiful."** (`UAFNiaToldHiPraise`)
  - Leads to: [UAFNiaAfterRegardsA3a](UAFNiaAfterRegardsA3a.md), [UAFNiaAfterRegardsA3b](UAFNiaAfterRegardsA3b.md)
  - Availability: always shown

## Full script

```
(empty)
```
