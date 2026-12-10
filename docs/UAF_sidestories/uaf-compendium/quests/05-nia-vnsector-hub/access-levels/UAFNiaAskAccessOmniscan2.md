# UAFNiaAskAccessOmniscan2

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 831 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessOmniscan2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskAccessOmniscan`.
- **Reached from:**
  - [UAFNiaAskAccessOmniscan](UAFNiaAskAccessOmniscan.md) (option: "Ask about the hidden Eyeseau feature")

## Conditions and variables checked

```
$option == UAFNiaAskAccessOmniscan
!$player.UAFAcquiredResonator
```

Variables / flags checked: `$option`, `$player.UAFAcquiredResonator`

## Text shown

> "You want that activated? Hmm..." The administrator ponders for a moment. "Sure, I can activate it for you, however, I'll need a core device." She pauses for a moment to send some material data to your holopad, it concerns some kind of rock.
>
> "That thing is called acoustic resonator metal, I'll need you to fetch it from Nur Mining Planet, you know, Alexandra's. With the material needed, I can help authorizing the use of the deep-space ping from the Eyeseau."
>
> "Know that I don't usually do this for anybody, its a powerful feature of Eyeseau vessel that is turned off by default."

## Images shown

_No image change._

## Player options

- **""I'll get the device at Nur.""** (`UAFNiaAskAccessOmniscanOk`)
  - Leads to: [UAFNiaAskAccessOmniscanOkResponse](UAFNiaAskAccessOmniscanOkResponse.md)
  - Availability: always shown
- **""Nevermind.""** (`UAFAskAccessNevermind`)
  - Leads to: [UAFNiaAskAccessCancelSelect](UAFNiaAskAccessCancelSelect.md)
  - Availability: always shown

## Full script

```
(empty)
```
