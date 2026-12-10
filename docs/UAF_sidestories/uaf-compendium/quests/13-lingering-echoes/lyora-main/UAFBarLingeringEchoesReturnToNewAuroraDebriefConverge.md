# UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1657 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventConverge`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptionA](UAFBarLingeringEchoesReturnToNewAuroraStartOptionA.md) (option: ""I see..."")
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptionB](UAFBarLingeringEchoesReturnToNewAuroraStartOptionB.md) (option: ""Is that so... understood."")
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptionC](UAFBarLingeringEchoesReturnToNewAuroraStartOptionC.md) (option: ""..."")
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptionD](UAFBarLingeringEchoesReturnToNewAuroraStartOptionD.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventConverge
```

Variables / flags checked: `$option`

## Text shown

> Crow's voice was slightly coarse on the ears. "As we suspected, this is yet another isolated but connected case related to the aforementioned threat. It may seem rather benign at first. Ordinary vessels crewed by human flesh and blood, but they are not. You may also recognize the men and women who served on those ships but they are not who you think they are. We have an official designation for this deceitful enemy. We call them 'Mimics'."  No one is shocked at the calmly delivered revelation.

## Images shown

_No image change._

## Player options

- **""Mimics?""** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Mimics"
```
