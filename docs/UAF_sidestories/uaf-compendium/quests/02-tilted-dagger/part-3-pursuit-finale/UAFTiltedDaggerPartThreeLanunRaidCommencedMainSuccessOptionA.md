# UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 394 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptA`.
- **Reached from:**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFire.md) (option: "Visit Yimie")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptA
```

Variables / flags checked: `$option`

## Text shown

> Asking around for Yimie leads you to the hangar. As she talks to your maintainers about what the prototype needs, you see an enthusiasm and peace that suits her quite well. As she goes over the cockpit, no doubt making microadjustments to suit her style.

## Images shown

- Portrait of `uaf_yimie`

## Player options

- **""Yimie.""** (`UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptACont`)
  - Leads to: [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionACont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionACont.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_yimie
```
