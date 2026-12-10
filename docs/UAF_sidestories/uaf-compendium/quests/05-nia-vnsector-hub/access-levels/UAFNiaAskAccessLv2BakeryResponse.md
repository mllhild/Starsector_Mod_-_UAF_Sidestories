# UAFNiaAskAccessLv2BakeryResponse

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 816 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2BakeryResponse`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskBakeryAccess`.
- **Reached from:**
  - [UAFNiaAskAccessLv2Bakery](UAFNiaAskAccessLv2Bakery.md) (option: "Ask about making a branch of UAF Interdimensional Confectionary")

## Conditions and variables checked

```
$option == UAFAskBakeryAccess
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "You are interested in making a branch? Great!"
>
> She ponders for a second, before continuing
> "I think you are capable of running one, but remember to always keep the quality of the product high, I also recommend you getting the Interdimensional microwave if you encounter one"
>
> "Here, just sign the contract and you are good to go, I'll give you the permits necessary."

## Images shown

_No image change._

## Player options

- **"Sign the papers right away"** (`UAFAskBakeryAccessSign`)
  - Leads to: [UAFNiaAskAccessLv2BakerySign](UAFNiaAskAccessLv2BakerySign.md)
  - Availability: always shown
- **"Nevermind, I changed my mind."** (`UAFAskBakeryAccessCancel`)
  - Leads to: [UAFNiaAskAccessLv2BakeryCancel](UAFNiaAskAccessLv2BakeryCancel.md)
  - Availability: always shown

## Full script

```
(empty)
```
