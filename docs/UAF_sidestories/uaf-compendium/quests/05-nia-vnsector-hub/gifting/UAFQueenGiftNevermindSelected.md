# UAFQueenGiftNevermindSelected

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 778 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenGiftNevermindSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenGiftNevermind`.
- **Reached from:**
  - [UAFQueenGiftNevermind](UAFQueenGiftNevermind.md) (option: ""Never mind, its nothing."")

## Conditions and variables checked

```
$option == UAFQueenGiftNevermind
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
