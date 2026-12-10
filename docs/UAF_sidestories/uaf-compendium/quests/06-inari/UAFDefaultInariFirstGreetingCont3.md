# UAFDefaultInariFirstGreetingCont3

_Quest line: Inari conversations · rules.csv row 886 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariFirstGreetingCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `InariGreetingCont3`.
- **Reached from:**
  - [UAFDefaultInariFirstGreetingCont2](UAFDefaultInariFirstGreetingCont2.md) (option: "Continue")

## Conditions and variables checked

```
$option == InariGreetingCont3
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metUAFInari = true
```

## Text shown

> She steps aside and gestures towards the window and the view behind her. From where you are, you see a stunning panoramic view of the city within Hem Fayette from a clean modern suburb filled with lush and verdant plants that naturally grow on New Auroria to an extensive city center filled with faint lights and colorful holographic billboards of Aurorian advertisements.
>
> Your observant eyes also noticed that they have agricultural farms hidden within bio-domes and a large mountain range in the distance as if they are trying to copy a part of New Aurorian's landscape in detail. The immersion was broken as soon as Inari tapped your shoulder and gives you a light-hearted smile before turning her attention to the city behind the window.

## Images shown

_No image change._

## Player options

- **"Continue"** (`InariGreetingCont4`)
  - Leads to: [UAFDefaultInariFirstGreetingCont4](UAFDefaultInariFirstGreetingCont4.md)
  - Availability: always shown

## Full script

```
$player.metUAFInari = true
AdjustRepActivePerson NEUTRAL 5
```
