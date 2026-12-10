# UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont3

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1661 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont3`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont2](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont2.md) (option: "Turn around...")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont3
```

Variables / flags checked: `$option`

## Text shown

> "As you can see, the Federation’s survival may depend on how much we can learn about these extra-terrestrial threats. However, we've deemed it appropriate to enact an information blackout on the topic, avoiding panic among our ranks and the public is vital at this time. Thus, you will report to me directly for further assignments and you will be compensated for your efforts."
>
> Crow whispers something in Mantis' ear. She gives a nod in response. Crow gestures his hand to the door, giving you permission to leave. "That'll be all, Starfarer."

## Images shown

- Portrait of `uaf_rear_admiral_davos_tamor`
- Second portrait `uaf_admiral_alyssa_pyre`

## Player options

- **"Exit the room"** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeEpilogue`)
  - Leads to: [UAFBarLingeringEchoesEpilogue](UAFBarLingeringEchoesEpilogue.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_rear_admiral_davos_tamor
ShowSecondPerson uaf_admiral_alyssa_pyre
SetTextHighlights "you will report to me directly"
```
