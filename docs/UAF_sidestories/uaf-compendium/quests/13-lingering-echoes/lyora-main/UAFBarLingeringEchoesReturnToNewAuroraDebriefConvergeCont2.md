# UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont2

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1660 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont2`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont1](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont1.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont2
```

Variables / flags checked: `$option`

## Text shown

> An uneasy silence keeps the atmosphere cold. Vice Admiral Naggy was the first to break the silence. "Well, it would seem we have our work cut out for us, ladies and gentlemen. I must be getting back. Commodore, shall I give you a lift back to your quarters?"
>
> Lyora nodded slowly. "Yeah... I need more hours in the simulator." The commodore was shaken, but she definitely had the fire of retribution in her eyes. The two made their exit. With the briefing concluded, you stood to follow them out.
>
> "Starfarer, a word." Crow's words are polite but his cold tone leaves no room for refusal.

## Images shown

- Illustration `space_bar` (vanilla/other illustration id)

## Player options

- **"Turn around..."** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont3`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont3](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont3.md)
  - Availability: always shown

## Full script

```
ShowImageVisual space_bar
```
