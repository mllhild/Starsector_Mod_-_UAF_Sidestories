# UAFFavoniusIceCreamRedFlagEventIntro

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1265 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEvent`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEvent](UAFFavoniusIceCreamRedFlagEvent.md) (option: "Visit the ice cream booth at the Favonius Beach")

## Conditions and variables checked

```
$option == FavoniusRedFlagEvent
!$global.UAFRedFlagEventMet
```

Variables / flags checked: `$global.UAFRedFlagEventMet`, `$option`

## Text shown

Extra text added by script:

```
AddText "Your shuttle lands safely at the station's main passenger bay. The concourse is buzzing with activity as you disembark, and the smell of ocean breeze carrying the scent of seaweed and saltwater assaults your nose."
```

## Images shown

_No image change._

## Player options

- **"Head to your destination"** (`FavoniusRedFlagEventCont`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventChoice](UAFFavoniusIceCreamRedFlagEventChoice.md)
  - Availability: always shown

## Full script

```
AddText "Your shuttle lands safely at the station's main passenger bay. The concourse is buzzing with activity as you disembark, and the smell of ocean breeze carrying the scent of seaweed and saltwater assaults your nose."
```
