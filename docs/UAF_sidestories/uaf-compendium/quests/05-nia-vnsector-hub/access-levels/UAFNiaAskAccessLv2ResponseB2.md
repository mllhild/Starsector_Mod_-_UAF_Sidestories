# UAFNiaAskAccessLv2ResponseB2

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 812 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv2ResponseB2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAffiliateAccess2`.
- **Reached from:**
  - [UAFNiaAskAccessLv2ResponseB](UAFNiaAskAccessLv2ResponseB.md) (option: "Say you understand")

## Conditions and variables checked

```
$option == UAFAskAffiliateAccess2
$id == uaf_niaauroria
$player.betrayedUAF
```

Variables / flags checked: `$id`, `$option`, `$player.betrayedUAF`

## Text shown

> "Well, luckily, I still haven't burned your old papers"
>
> "Plus, you make up for resigning your commission too, I'll reinstate the access and readded you into the program, make sure to check favonius monthly."

## Images shown

_No image change._

## Player options

- **"Say thank you and cut the comm link"** (`UAFAskAffiliateAccessDone`)
  - Leads to: [UAFNiaAskAccessLv2ResponseBDone](UAFNiaAskAccessLv2ResponseBDone.md)
  - Availability: always shown

## Full script

```
UAFAccessLevel GrantAccess2
```
