# UAFTouristWarMemorialVisit

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1231 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialVisit`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialInteriorVisitOptionMain`.
- **Reached from:**
  - [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md) (option: "Visit the war memorial")
  - [UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit](UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit.md) (option: "Return")
  - [UAFTouristWarMemorialInteriorMiddlePlaque](UAFTouristWarMemorialInteriorMiddlePlaque.md) (option: "Return")
  - [UAFTouristWarMemorialInteriorWallMuralFirstVisit](UAFTouristWarMemorialInteriorWallMuralFirstVisit.md) (option: "Return")
  - [UAFTouristWarMemorialInteriorWallMural](UAFTouristWarMemorialInteriorWallMural.md) (option: "Return")
  - [UAFTouristWarMemorialInteriorPillarsFirstVisit](UAFTouristWarMemorialInteriorPillarsFirstVisit.md) (option: "Return")
  - [UAFTouristWarMemorialInteriorPillars](UAFTouristWarMemorialInteriorPillars.md) (option: "Return")

## Conditions and variables checked

```
$option == UAFWarMemorialInteriorVisitOptionMain
```

Variables / flags checked: `$option`

## Text shown

> The memorial is a lot more plain than you would expect for a war memorial, no statues of heroes or epic holo-vids of the space battle. There are a few things that stand out, though.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"The plaque in the middle"** (`UAFWarMemorialMiddlePlaqueOption`)
  - Leads to: [UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit](UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit.md), [UAFTouristWarMemorialInteriorMiddlePlaque](UAFTouristWarMemorialInteriorMiddlePlaque.md)
  - Availability: always shown
- **"The wall-to-wall mural of the battle"** (`UAFWarMemorialWallMuralOption`)
  - Leads to: [UAFTouristWarMemorialInteriorWallMuralFirstVisit](UAFTouristWarMemorialInteriorWallMuralFirstVisit.md), [UAFTouristWarMemorialInteriorWallMural](UAFTouristWarMemorialInteriorWallMural.md)
  - Availability: always shown
- **"The memorial pillars"** (`UAFWarMemorialPillarsOption`)
  - Leads to: [UAFTouristWarMemorialInteriorPillarsFirstVisit](UAFTouristWarMemorialInteriorPillarsFirstVisit.md), [UAFTouristWarMemorialInteriorPillars](UAFTouristWarMemorialInteriorPillars.md)
  - Availability: always shown
- **"Leave"** (`UAFWarMemorialLeave1`)
  - Leads to: [UAFTouristWarMemorialLeave1](UAFTouristWarMemorialLeave1.md)
  - Availability: always shown

## Full script

```
SetShortcut UAFWarMemorialLeave1 "ESCAPE"
ShowDefaultVisual
```
