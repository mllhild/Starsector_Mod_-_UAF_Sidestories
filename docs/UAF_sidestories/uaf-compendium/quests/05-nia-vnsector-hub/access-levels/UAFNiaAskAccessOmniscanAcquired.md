# UAFNiaAskAccessOmniscanAcquired

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 833 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessOmniscanAcquired`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskAccessOmniscan`.
- **Reached from:**
  - [UAFNiaAskAccessOmniscan](UAFNiaAskAccessOmniscan.md) (option: "Ask about the hidden Eyeseau feature")

## Conditions and variables checked

```
$option == UAFNiaAskAccessOmniscan
$player.UAFAcquiredResonator
```

Variables / flags checked: `$option`, `$player.UAFAcquiredResonator`

## Text shown

> "I see, so you've acquired the device, then let us begin the preparation."
>
> "Please meet me in the docking bay." The holo-screen turns off.

## Images shown

_No image change._

## Player options

- **"Go towards the docking bay"** (`UAFNiaAskAccessOmniscanB`)
  - Leads to: [UAFNiaAskAccessOmniscanAcquiredB](UAFNiaAskAccessOmniscanAcquiredB.md)
  - Availability: always shown

## Full script

```
(empty)
```
