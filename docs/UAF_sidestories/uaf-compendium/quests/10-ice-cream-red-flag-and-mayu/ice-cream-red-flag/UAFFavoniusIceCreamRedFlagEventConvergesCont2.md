# UAFFavoniusIceCreamRedFlagEventConvergesCont2

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1275 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventConvergesCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventConvergeCont2`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventConvergesCont1](UAFFavoniusIceCreamRedFlagEventConvergesCont1.md) (option: "Watch the scene unfold")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventConvergeCont2
```

Variables / flags checked: `$option`

## Text shown

> Before he can finish his protest, the white-haired woman suddenly breaks one of his fingers. Crack! An audible sound that can only be heard by the three of you. "AAAAAGHHH!!! You're crazy! I'll kill you! I'll—" 
>
> His scream of anguish gets interrupted by another cracking sound. "AAAGH! IT HURTS! IT HURTS!" 
>
> Once again, she breaks his finger. "I'm sorry, could you repeat that?" The man can only break down in uncontrollable tears.

## Images shown

- Sound/music: `PlayCustomSFX SFXRedFlagCrack`

## Player options

- **""...""** (`FavoniusRedFlagEventConvergeCont3`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConvergesCont3](UAFFavoniusIceCreamRedFlagEventConvergesCont3.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "200,120,125,255"
SetTextHighlights "You will kill who? Can you repeat that again?"
PlayCustomSFX SFXRedFlagCrack
```
