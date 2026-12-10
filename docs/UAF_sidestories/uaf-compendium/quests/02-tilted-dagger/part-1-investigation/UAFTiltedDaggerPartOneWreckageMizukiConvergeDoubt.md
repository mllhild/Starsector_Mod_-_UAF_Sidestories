# UAFTiltedDaggerPartOneWreckageMizukiConvergeDoubt

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 132 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneWreckageMizukiConvergeDoubt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeDoubt`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneWreckageMizukiConverge](UAFTiltedDaggerPartOneWreckageMizukiConverge.md) (option: "Doubt her")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeDoubt
```

Variables / flags checked: `$option`

## Text shown

> As she says this, a ping comes in on your TriPad. Yimie's been cornered. Mizuki smirks. "Well, regardless of whether you believe me or not, we need to hurry to Nur. The Resolution was homeported there, so that's where her trial will be held, and I'm the only one who can testify that she's not the mole. We can worry about setting things straight afterwards."
>
> "Just so you know, we are technically in an active crime scene. You may have to give up this wreck when we get back to port just to prove all three of us weren't involved in this mess."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOneWreckageMizukiOptionConvergeCont`)
  - Leads to: [UAFTiltedDaggerPartOneWreckageMizukiConvergeCont](UAFTiltedDaggerPartOneWreckageMizukiConvergeCont.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Nur" "You may have to give up this wreck"
```
