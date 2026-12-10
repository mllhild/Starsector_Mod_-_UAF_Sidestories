# CBUAFMimic

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1704 · [back to chart](README.md)_

## Event name (rules.csv id)

`CBUAFMimic`

## How it starts / trigger

- **Trigger:** `CBUAFMimicOfferDesc`
- Fired by the game or the mod's Java code whenever `CBUAFMimicOfferDesc` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_rear_admiral_davos_tamor
```

Variables / flags checked: `$id`

## Text shown

> A new holoscreen appears as he taps his pen on the table gently. His face is stoic as he continues. "Thanks to STRACOM, AINTCOM and other relevant offices, we managed to compile enough information to believe that your target might be lingering somewhere in $bcb_systemName, $bcb_dist light-years from here."
>
> "Due to the sensitive nature of this mission, an information blackout is in effect but it won’t last long until someone starts pulling at the good yarn we've spun. We estimated that you might have up to $bcb_days days to complete your task."
>
> "I am officially authorized by the Integrated General Headquarters over at New Aurora to compensate you for your efforts. We will grant you $bcb_reward credits plus an additional amount in local currency upon mission completion, including a bonus for maintaining your silence over this matter." The screen fades away as the briefing ends. "So, are you up to the task, Starfarer?"

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
Highlight $bcb_systemName $bcb_dist  $bcb_days possible danger $bcb_reward
#$uaf_mimic_cc_reward_str
```
