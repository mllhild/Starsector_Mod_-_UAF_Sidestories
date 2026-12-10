# UAFTiltedDaggerPartThreeLanunRaidCommencedOptionASuccess

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 378 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedOptionASuccess`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedOptionACont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA.md) (option: ""I do."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedOptionACont
UAFRelationCheck ">" 10
```

Variables / flags checked: `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> Yimie understandably grumbles. Mizuki is quickly stabilized and loaded into the Weapons Systems Officer's seat, behind Yimie, and she quickly takes off and rejoins the fleet.
>
> "You better open me a bar tab when we get back, Starfarer."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccess`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccess](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccess.md)
  - Availability: always shown

## Full script

```
(empty)
```
