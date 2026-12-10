# UAFNiaAskAccessLv2ResponseB

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 811 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2ResponseB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAffiliateAccess`.
- **Reached from:**
  - [UAFNiaAskAccessLv2](UAFNiaAskAccessLv2.md) (option: "Ask about UAF Affiliate Program.")

## Conditions and variables checked

```
$option == UAFAskAffiliateAccess
$id == uaf_niaauroria
$player.betrayedUAF
```

Variables / flags checked: `$id`, `$option`, `$player.betrayedUAF`

## Text shown

> "You understand that affiliate program is only available for those whom is commissioned by UAF or is allied to the faction, right?"

## Images shown

_No image change._

## Player options

- **"Say you understand"** (`UAFAskAffiliateAccess2`)
  - Leads to: [UAFNiaAskAccessLv2ResponseB2](UAFNiaAskAccessLv2ResponseB2.md)
  - Availability: always shown

## Full script

```
(empty)
```
