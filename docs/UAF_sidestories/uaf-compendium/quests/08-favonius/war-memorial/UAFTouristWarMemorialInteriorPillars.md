# UAFTouristWarMemorialInteriorPillars

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1245 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialInteriorPillars`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialPillarsOption`.
- **Reached from:**
  - [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md) (option: "The memorial pillars")

## Conditions and variables checked

```
$option == UAFWarMemorialPillarsOption
$player.UAFWarMemorialPillarsFirstVisit
```

Variables / flags checked: `$option`, `$player.UAFWarMemorialPillarsFirstVisit`

## Text shown

> Each pillar in the room is engraved with dozens of names. Each one represents someone who either donated to the restoration and reconstruction of the planet, or aided in search and rescue efforts.

## Images shown

_No image change._

## Player options

- **"Return"** (`UAFWarMemorialInteriorVisitOptionMain`)
  - Leads to: [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md)
  - Availability: always shown

## Full script

```
UAFTouristWarMemorialCMD showUAFSupporters
```
