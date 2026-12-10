# UAF_VNSectorHaveYouHeardReply

_Quest line: Market flavour text and VNSector framework · rules.csv row 1750 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAF_VNSectorHaveYouHeardReply`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse
```

Variables / flags checked: `$option`

## Text shown

> $name wonders what to say, but has come up with nothing.
> OR
> $name gives a blank stare.
> OR
> $name wonders what you're trying to do here.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
```
