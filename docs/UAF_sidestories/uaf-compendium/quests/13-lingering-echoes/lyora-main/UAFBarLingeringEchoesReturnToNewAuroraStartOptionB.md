# UAFBarLingeringEchoesReturnToNewAuroraStartOptionB

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1653 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraStartOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptB`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptions](UAFBarLingeringEchoesReturnToNewAuroraStartOptions.md) (option: ""Which fleet do you serve with?"")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptB
```

Variables / flags checked: `$option`

## Text shown

> "We serve the one and only. Her Royal Majesty, The Permaisuri Aeria Charlotte the Third. Our 'fleet' assignment is irrelevant as we are one under the same flag." His calm voice does not conceal the fervor in his words. Before you can respond, he continues.
>
> "Do not stray from the topic at hand, Starfarer. We are in the business of acquiring critical information regarding a potential threat. Even a slight delay such as this may yield unwanted consequences." You look to the woman, wondering if she has anything else to add, but she only gazes at you placidly. Your eyes suddenly notice the stump on her arm.

## Images shown

_No image change._

## Player options

- **""Is that so... understood.""** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConverge`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge](UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge.md)
  - Availability: always shown

## Full script

```
(empty)
```
