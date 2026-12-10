# UAFTiltedDaggerPartOneWreckageMizukiOptionACont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 119 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiOptionACont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_WreckageMizukiOptionA1`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionA](UAFTiltedDaggerPartOneWreckageMizukiOptionA.md) (option: ""She came to Lunamun chasing Captain Mizuki, now the MPs are searching for her for treason."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_WreckageMizukiOptionA1
```

Variables / flags checked: `$option`

## Text shown

> "She came searching for m- But I’ve been here this entire time! Who told her I-...! That goddamn…" Some more cursing comes from the woman. "Just give me a sec." After another minute of cursing and shuffling, the woman slowly emerges from the armory with her arms raised, hands empty.

## Images shown

_No image change._

## Player options

- **"You fill her in on why you’re here."** (`UAFTiltedDaggerPartOneWreckageMizukiOptionConverge`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiConverge](UAFTiltedDaggerPartOneWreckageMizukiConverge.md)
  - Availability: always shown

## Full script

```
(empty)
```
