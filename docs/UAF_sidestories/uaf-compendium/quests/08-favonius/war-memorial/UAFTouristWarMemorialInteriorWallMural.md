# UAFTouristWarMemorialInteriorWallMural

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1241 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialInteriorWallMural`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialWallMuralOption`.
- **Reached from:**
  - [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md) (option: "The wall-to-wall mural of the battle")

## Conditions and variables checked

```
$option == UAFWarMemorialWallMuralOption
$player.UAFWarMemorialWallMuralFirstVisit
```

Variables / flags checked: `$option`, `$player.UAFWarMemorialWallMuralFirstVisit`

## Text shown

> On the wall there was a large mural of the coastline, an Auroran looking skyward. Where the sky should be were streaks of falling debris as they entered the atmosphere and brilliant explosions tearing apart the ships in orbit, the sunset dying everything red. The sign positioned underneath the center of the mural is a map containing the various landing sites of major wrecks, as well as descriptions of each ship at each crash site.

## Images shown

- Illustration `uaf_favonius_tourism_war_remembrance` → `graphics/illustrations/war_memorial/uaf_favonius_tourism_war_remembrance.png`

## Player options

- **"Return"** (`UAFWarMemorialInteriorVisitOptionMain`)
  - Leads to: [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md)
  - Availability: always shown

## Full script

```
ShowImageVisual uaf_favonius_tourism_war_remembrance
UAFTouristWarMemorialCMD showWarPhotographer
```
