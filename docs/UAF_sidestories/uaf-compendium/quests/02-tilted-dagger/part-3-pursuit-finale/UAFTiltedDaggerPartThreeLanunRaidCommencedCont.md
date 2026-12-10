# UAFTiltedDaggerPartThreeLanunRaidCommencedCont

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 373 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCommencedCont`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedStart](UAFTiltedDaggerPartThreeLanunRaidCommencedStart.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCommencedCont
```

Variables / flags checked: `$option`

## Text shown

> Returning your attention to your surroundings, you find that most of your casualties are minor… Save for Mizuki. From your cursory glance, you see two shots to the chest. She needs surgery.
>
> You look for Yimie, finding her fuming. Before you can call out to her, she immediately jumps into the cockpit of the Hyper Aria in order to pursue the frigate. You reach for your commlink, connecting to her as she begins to run pre-flight checks

## Images shown

- Conversation with (portrait) `uaf_yimie`

## Player options

- **"Order Yimie to take Mizuki back to the flagship"** (`UAFTiltedDaggerPartThree_LanunRaidCommencedOptionA`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA.md)
  - Availability: always shown
- **"Tell Yimie to shoot the stragglers down"** (`UAFTiltedDaggerPartThree_LanunRaidCommencedOptionB`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_yimie true true
```
