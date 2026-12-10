# UAFBarLingeringEchoesBarAfterReady

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1621 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarAfterReady`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_Continue2`.
- **Reached from:**
  - [UAFBarLingeringEchoesReady](UAFBarLingeringEchoesReady.md) (option: "Continue listening")
  - [UAFBarLingeringEchoesBarReturnAfterPreperations](UAFBarLingeringEchoesBarReturnAfterPreperations.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_Continue2
```

Variables / flags checked: `$option`

## Text shown

> Naggy instructs the Neuko maid to clear the room and give you three some privacy. The beach-side window shutters close down and doors lock automatically after the android secures the floor. The mood in the air immediately thickens with tension. The jovial atmosphere has completely evaporated.

## Images shown

_No image change._

## Player options

- **""...""** (`UAF_LingeringEcho_Continue3`)
  - Leads to: [UAFBarLingeringEchoesBarAfterReady2](UAFBarLingeringEchoesBarAfterReady2.md)
  - Availability: always shown

## Full script

```
(empty)
```
