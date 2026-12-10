# UAFAlexandraGiftNevermindSelected

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 755 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraGiftNevermindSelected`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraGiftNevermind`.
- **Reached from:**
  - [UAFAlexandraGiftNevermind](UAFAlexandraGiftNevermind.md) (option: ""Never mind, its nothing."")

## Conditions and variables checked

```
$option == UAFAlexandraGiftNevermind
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
