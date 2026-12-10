# UAFNiaAskAccessLv3ResponseB

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 826 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv3ResponseB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAuroriaAccess`.
- **Reached from:**
  - [UAFNiaAskAccessLv3](UAFNiaAskAccessLv3.md) (option: "Request the audience with the Monarch")

## Conditions and variables checked

```
$option == UAFAskAuroriaAccess
$id == uaf_niaauroria
$player.betrayedUAF
```

Variables / flags checked: `$id`, `$option`, `$player.betrayedUAF`

## Text shown

> "Huh, you want to meet with the queen?"
>
> The woman sighs and shakes her head.
>
> "What a bold ask for someone who once resigned from the commission"

## Images shown

_No image change._

## Player options

- **"Try to convince her"** (`UAFAskAuroriaAccess2`)
  - Leads to: [UAFNiaAskAccessLv3Response2](UAFNiaAskAccessLv3Response2.md), [UAFNiaAskAccessLv3Response2B](UAFNiaAskAccessLv3Response2B.md)
  - Availability:
    - costs 2 story point(s) (set by [UAFNiaAskAccessLv3ResponseB](UAFNiaAskAccessLv3ResponseB.md))
- **"Don't push it further"** (`UAFAskAuroriaAccessCancel`)
  - Leads to: [UAFNiaAskAccessLv3Cancel](UAFNiaAskAccessLv3Cancel.md)
  - Availability: always shown

## Full script

```
SetStoryOption UAFAskAuroriaAccess2 2 askNiaAuroriaB ui_char_spent_story_point "You make a convincing argument."
```
