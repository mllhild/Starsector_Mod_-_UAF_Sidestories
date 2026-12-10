# UAFTouristWarMemorialLeave1

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1232 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialLeave1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialLeave1`.
- **Reached from:**
  - [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md) (option: "Leave")

## Conditions and variables checked

```
$option == UAFWarMemorialLeave1
```

Variables / flags checked: `$option`

## Text shown

> You exit the war memorial, still pondering what you saw and, perhaps, felt.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFTouristWarMemorialMainOptions` → [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md)

## Full script

```
FireBest UAFTouristWarMemorialMainOptions
```
