# UAFBarLingeringEchoesReady

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1616 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReady`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_Ready`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarAfterStart](UAFBarLingeringEchoesBarAfterStart.md) (option: ""I'm ready."")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_Ready
```

Variables / flags checked: `$option`

## Text shown

> "Excellent. Without further ado, let's begin the briefing."

## Images shown

_No image change._

## Player options

- **"Continue listening"** (`UAF_LingeringEcho_Continue2`)
  - Leads to: [UAFBarLingeringEchoesBarAfterReady](UAFBarLingeringEchoesBarAfterReady.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "the 1st Cruiser Squadron 'Lion'"
```
