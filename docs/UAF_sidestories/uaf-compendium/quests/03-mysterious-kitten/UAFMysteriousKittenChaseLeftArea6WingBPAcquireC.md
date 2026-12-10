# UAFMysteriousKittenChaseLeftArea6WingBPAcquireC

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 535 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea6WingBPAcquireC`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemC`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea6](UAFMysteriousKittenChaseLeftArea6.md) (option: "Open a can of seafood paste and hope to lure it out (Consumes 3 SP)")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemC
```

Variables / flags checked: `$option`

## Text shown

> After placing the opened can of seafood paste on the ground, you hide behind stacks of boxes. Silently, you lie in wait for the feline to appear.
>
> Not long after, the seafood paste's strong scent has successfully attracted the kitten. It cautiously scans the area before taking the bait. Now, that the kitten has been occupied, you approach it with extreme care, slowly but surely closing the distance. The kitten's head, as if clairvoyant, suddenly turns to you before jolting away towards the pile of rubbish, using it as a platform from which to better scamper up the wall.
>
> Aware of the slim chance of success, you shrug off your defeat. As you walk away, you squint your eyes and notice something glinting on the ground; it must have fallen down from the pile when the kitten made its escape.

## Images shown

- Sound/music: `PlayCustomSFX SFXStoryPointsSpent`

## Player options

- **"Take a closer look and pick it up"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemCPickup`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup.md)
  - Availability: always shown

## Full script

```
UAFVN SpendStoryPoints 3
PlayCustomSFX SFXStoryPointsSpent
```
