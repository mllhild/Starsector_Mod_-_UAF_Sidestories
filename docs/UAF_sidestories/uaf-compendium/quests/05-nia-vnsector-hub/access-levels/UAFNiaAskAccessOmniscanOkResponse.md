# UAFNiaAskAccessOmniscanOkResponse

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 832 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessOmniscanOkResponse`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskAccessOmniscanOk`.
- **Reached from:**
  - [UAFNiaAskAccessOmniscan2](UAFNiaAskAccessOmniscan2.md) (option: ""I'll get the device at Nur."")

## Conditions and variables checked

```
$option == UAFNiaAskAccessOmniscanOk
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFAcquireResonatorStart = true
```

## Text shown

> "Great, I'll be waiting for your return. Good luck out there."

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
$player.UAFAcquireResonatorStart = true
FireAll PopulateOptions
ShowPersonVisual
```
