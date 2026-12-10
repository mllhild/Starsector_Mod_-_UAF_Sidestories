# UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 376 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedOptionA`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedCont](UAFTiltedDaggerPartThreeLanunRaidCommencedCont.md) (option: "Order Yimie to take Mizuki back to the flagship")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedOptionA
```

Variables / flags checked: `$option`

## Text shown

> You call out for a medic before trying to stem the bleeding. "Yimie! Listen to me. Mizuki's been hit. I need you to take her back to the flagship." You apply pressure on the wound, doing your best to stem the bleeding.
>
> She pauses. "Do you know what you’re asking me?"

## Images shown

_No image change._

## Player options

- **""I do.""** (`UAFTiltedDaggerPartThree_LanunRaidCommencedOptionACont`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionASuccess](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionASuccess.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail.md)
  - Availability: always shown

## Full script

```
(empty)
```
