# UAFddroObjectInteraction

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 956 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFddroObjectInteraction`

## How it starts / trigger

- **Trigger:** `OpenInteractionDialog`
- Fired by the game or the mod's Java code whenever `OpenInteractionDialog` runs and the conditions below are true.

## Conditions and variables checked

```
$uaf_ddro_target score:1000
Call $ddro_ref updateData
```

Variables / flags checked: `$ddro_ref`, `$uaf_ddro_target`

Condition commands: `Call`

## Text shown

> Your nav officer reports that your $shipOrFleet has arrived at the coordinates provided by $ddro_personName. The $ddro_thing is held gently in a cargo drone's manipulator arms, ready for deployment.
>
> The go-button flashes softly on your command interface.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Drop it off in a stable orbit"** (`uaf_ddro_scan`)
  - Leads to: [UAFddroObjectScan](UAFddroObjectScan.md)
  - Availability: always shown
- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
```
