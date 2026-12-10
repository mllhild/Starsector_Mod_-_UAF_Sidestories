# UAFNiaAskAccessLv3Response2B

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 827 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessLv3Response2B`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAskAuroriaAccess2`.
- **Reached from:**
  - [UAFNiaAskAccessLv3Response](UAFNiaAskAccessLv3Response.md) (option: "Try to convince her")
  - [UAFNiaAskAccessLv3ResponseB](UAFNiaAskAccessLv3ResponseB.md) (option: "Try to convince her")

## Conditions and variables checked

```
$option == UAFAskAuroriaAccess2
$id == uaf_niaauroria
$player.betrayedUAF
```

Variables / flags checked: `$id`, `$option`, `$player.betrayedUAF`

Variables / flags set:

```
$player.UAFNiaSendingRegards = true
```

## Text shown

> The woman sighs.
> "Fine then, technically you are suitable to ask for such clearance anyway, even if you betrayed my trust once. Just don't do anything stupid while you are visiting auroria."
>
> "Also, make sure you bring more choco lava cake and send my regards to my daughter aboard the Capital Guard."

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
UAFAccessLevel GrantAccess3
FireAll PopulateOptions
ShowPersonVisual
$player.UAFNiaSendingRegards = true
```
