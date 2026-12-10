# VNSectorChatResponseGenInd

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 721 · [back to chart](README.md)_

## Event name (rules.csv id)

`VNSectorChatResponseGenInd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](VNSectorChatInd.md) (option: "<Chat>")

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

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
FireAll UAF_PopulateVNSector
```
