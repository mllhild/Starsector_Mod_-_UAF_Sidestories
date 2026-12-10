# UAFTiltedDaggerPartOneYimieOptionBContinue

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 52 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieOptionBContinue`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieOptionB_Continue`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieOptionBShakehand](UAFTiltedDaggerPartOneYimieOptionBShakehand.md) (option: "Continue")
  - [UAFTiltedDaggerPartOneYimieOptionBRefuse](UAFTiltedDaggerPartOneYimieOptionBRefuse.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieOptionB_Continue
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPart1ProceedToWreckage = true
$global.UAFTiltedDaggerPart1RouteBEnd = true
```

## Text shown

> You know she's taking a risk, putting her fate in your hands. But you reassure her that you’ll do what you can.
>
> Your TriPad terminal chimes in your pocket. "The coordinates of the Resolution are there in nearby Entiaris. With any luck, you'll find something. Goodbye for now, rhean." She's gone before you can ask her what a rhean is.

## Images shown

_No image change._

## Player options

- **"Leave and head towards the coordinates"** (`UAFTiltedDaggerPartOne_YimieOptionB_End`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionBEnd](UAFTiltedDaggerPartOneYimieOptionBEnd.md)
  - Availability: always shown

## Full script

```
UAFTiltedDaggerSpawnZepporiaDerelict
UAFTiltedDaggerSpawnFleet spawnEntiarisPirateFleet
$global.UAFTiltedDaggerPart1ProceedToWreckage = true
BeginMission UAFTiltedDaggerMission
SetTextHighlights "Resolution", "Entiaris", "rhean"
$global.UAFTiltedDaggerPart1RouteBEnd = true
```
