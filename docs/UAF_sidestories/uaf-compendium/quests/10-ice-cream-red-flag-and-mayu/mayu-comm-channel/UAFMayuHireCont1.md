# UAFMayuHireCont1

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1313 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuHireCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFmayuHireYesCont1`.
- **Reached from:**
  - [UAFMayuHireCont](UAFMayuHireCont.md) (option: ""Looking forward to having you aboard. Welcome to the crew..."")

## Conditions and variables checked

```
$option == UAFmayuHireYesCont1
$id == uaf_mayu
```

Variables / flags checked: `$id`, `$option`

## Text shown

> Despite her bright smile and breezy attitude, you catch a strange look in her eyes – focus, anticipation, or perhaps something more.
>
> Mei Yu could prove a valuable asset... or lead you down a dangerous path. Time will tell which way the scales will tip.

## Images shown

- Illustration `meiyu_cg` → `graphics/illustrations/meiyu_recruitment.png`

## Player options

- **"Leave"** (`UAFmayuHireEND`)
  - Leads to: [UAFMayuHireContEND](UAFMayuHireContEND.md)
  - Availability: always shown

## Full script

```
ShowImageVisual meiyu_cg
MovePersonToMarket uaf_mayu uaf_nova_drive_yards_market
```
