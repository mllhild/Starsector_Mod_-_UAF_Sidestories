# UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 384 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedOptionB`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedCont](UAFTiltedDaggerPartThreeLanunRaidCommencedCont.md) (option: "Tell Yimie to shoot the stragglers down")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedOptionB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPartThree_BadConclusion = true
```

## Text shown

> Yimie takes off in pursuit, leaving you and your team to escort the fatally wounded Mizuki back to the dock. It takes you a few minutes for you and your teams to get her a transport. As you prepare for liftoff, you see a burst of orange behind the transport.
>
> The frigate erupts into a fireball, spilling debris. Yimie reports success with a hint of pride, but Mizuki dies en route back to the fleet. You feel little glory. With hands slick with Mizuki’s blood, you reach up to close her eyelids. Revenge on her killers is cold comfort.

## Images shown

_No image change._

## Player options

- **""...""** (`UAFTiltedDaggerPartThree_LanunRaidCommencedOptionBCont`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont.md)
  - Availability: always shown

## Full script

```
SetTextHighlightColors "155,0,0,255"
SetTextHighlights "Mizuki dies"
$global.UAFTiltedDaggerPartThree_BadConclusion = true
```
