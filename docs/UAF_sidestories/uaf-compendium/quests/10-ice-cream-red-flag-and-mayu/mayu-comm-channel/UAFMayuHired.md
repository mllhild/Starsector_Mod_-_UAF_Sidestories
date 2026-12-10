# UAFMayuHired

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1311 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHired`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuHireYes`.
- **Reached from:**
  - [UAFMayuHireIntroCont3](UAFMayuHireIntroCont3.md) (option: ""Sure... you can join my fleet." (Recruit her for 2 story points)")

## Conditions and variables checked

```
$option == UAFmayuHireYes
```

Variables / flags checked: `$option`

## Text shown

> "Excellent! I'll be ready momentarily." The connection cuts off before you can object.
>
> Suddenly alone, doubt gnaws at you. Did you make the right call? You try to convince yourself – better data means a stronger fleet, a stronger Federation - surely this is in your best interest, right?

## Images shown

- Sound/music: `PlayCustomSFX SFXStoryPointsSpent`

## Player options

- **""...""** (`UAFmayuHireYesCont`)
  - Leads to: [UAFMayuHireCont](UAFMayuHireCont.md)
  - Availability: always shown

## Full script

```
UAFVN SpendStoryPoints 2
PlayCustomSFX SFXStoryPointsSpent
```
