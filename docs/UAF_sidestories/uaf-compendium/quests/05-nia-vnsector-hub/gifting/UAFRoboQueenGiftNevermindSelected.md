# UAFRoboQueenGiftNevermindSelected

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 787 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenGiftNevermindSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenGiftNevermind`.
- **Reached from:**
  - [UAFRoboQueenGiftNevermind](UAFRoboQueenGiftNevermind.md) (option: ""Never mind, its nothing."")

## Conditions and variables checked

```
$option == UAFRoboQueenGiftNevermind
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
