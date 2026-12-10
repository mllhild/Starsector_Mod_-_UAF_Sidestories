# UAFNiaGiftNevermindSelected

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 741 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGiftNevermindSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaGiftNevermind`.
- **Reached from:**
  - [UAFNiaGiftNevermind](UAFNiaGiftNevermind.md) (option: ""Never mind, its nothing."")

## Conditions and variables checked

```
$option == UAFNiaGiftNevermind
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
FireAll UAF_PopulateVNSector
```
