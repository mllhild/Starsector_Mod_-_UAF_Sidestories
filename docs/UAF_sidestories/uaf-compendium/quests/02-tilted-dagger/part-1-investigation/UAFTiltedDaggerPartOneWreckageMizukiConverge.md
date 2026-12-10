# UAFTiltedDaggerPartOneWreckageMizukiConverge

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 130 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiConverge`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOneWreckageMizukiOptionConverge`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionACont](UAFTiltedDaggerPartOneWreckageMizukiOptionACont.md) (option: "You fill her in on why you’re here.")
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionC](UAFTiltedDaggerPartOneWreckageMizukiOptionC.md) (option: "You fill her in on why you’re here.")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOneWreckageMizukiOptionConverge
```

Variables / flags checked: `$option`

## Text shown

> "I am Captain Mizuki Yamazaki, a former Aviation Officer aboard the UAFS Resolution." She looks at you dead in the eye. "You're the one in charge here, right? What do you mean that the authorities are looking for Yimie?" 
>
> You fill in about what transpired in Lunamun. Mizuki curses under her breath. "And she thinks I'm the saboteur, huh?" She shakes her head. "Hate to tell you this but it’s not me. As for my disappearances, it’s because I was investigating them myself. I almost had them, when the ambush occurred. While everyone was in a panic, they got the jump on me. When I woke up, I was already locked in here."

## Images shown

_No image change._

## Player options

- **"Believe her"** (`UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeBelieve`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiConvergeBelieve](UAFTiltedDaggerPartOneWreckageMizukiConvergeBelieve.md)
  - Availability: always shown
- **"Doubt her"** (`UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeDoubt`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiConvergeDoubt](UAFTiltedDaggerPartOneWreckageMizukiConvergeDoubt.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Mizuki Yamazaki"
UAFTiltedDaggerPartOneWreckageCMD MizukiIntroductionNameReveal
```
