# UAFNiaAskAccessLv2Response

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 807 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2Response`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAffiliateAccess`.
- **Reached from:**
  - [UAFNiaAskAccessLv2](UAFNiaAskAccessLv2.md) (option: "Ask about UAF Affiliate Program.")

## Conditions and variables checked

```
$option == UAFAskAffiliateAccess
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Oh, so you've heard about the affiliate program? Yeah, its a new program proposed by the governing body in favonius."
>
> She take a sip of her cup before continuing.
>
> "Are you interested in that? Favonius always has this abundance of supplies and fuel for some reason, so we are giving some of them away, but you are still required to register."
>
> "Based on my observation, you are actually eligible for that, you want to register for the program? We just need to ask for your loyalty, and to sign some of these papers."
>
> You can see some paper gets printed on the computer's tray.
>
> "Yeah, just sign those, its nothing important, just basic stuff."

## Images shown

_No image change._

## Player options

- **"Sign the papers right away"** (`UAFAskAffiliateAccessSign`)
  - Leads to: [UAFNiaAskAccessLv2Sign](UAFNiaAskAccessLv2Sign.md)
  - Availability: always shown
- **"Nevermind, I changed my mind."** (`UAFAskAffiliateAccessCancel`)
  - Leads to: [UAFNiaAskAccessLv2Cancel](UAFNiaAskAccessLv2Cancel.md)
  - Availability: always shown

## Full script

```
(empty)
```
