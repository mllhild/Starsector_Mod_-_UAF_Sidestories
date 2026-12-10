# UAFddroObjectScan

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 957 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFddroObjectScan`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_ddro_scan`.
- **Reached from:**
  - [UAFddroObjectInteraction](UAFddroObjectInteraction.md) (option: "Drop it off in a stable orbit")

## Conditions and variables checked

```
$option == uaf_ddro_scan score:1000
```

Variables / flags checked: `$option`

Variables / flags set:

```
$uaf_ddro_completed = true
```

## Text shown

> The bay doors open, and the cargo drone extends its arms. Then, gently, its manipulators release.
>
> It is now done. Whatever 'it' is.

## Images shown

_No image change._

## Player options

- **"Leave"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
$uaf_ddro_completed = true
Call $ddro_ref updateStage
```
