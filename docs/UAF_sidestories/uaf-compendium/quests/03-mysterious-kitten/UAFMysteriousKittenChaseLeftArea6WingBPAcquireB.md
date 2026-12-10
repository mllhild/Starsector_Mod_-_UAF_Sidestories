# UAFMysteriousKittenChaseLeftArea6WingBPAcquireB

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 532 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseLeftArea6WingBPAcquireB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemB`.
- **Reached from:**
  - [UAFMysteriousKittenChaseLeftArea6](UAFMysteriousKittenChaseLeftArea6.md) (option: "Contact somebody for help (Consumes 2 SP)")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemB
```

Variables / flags checked: `$option`

## Text shown

> Curious, you rummage through the pile only to discover that there's a data storage device. The item is still functional but you notice that there is a security lock that prevents any access to its contents.
>
> You contact a tech specialist from your fleet and inform them about the data storage device. They instruct you to connect your TriPad to the device, through which the specialist starts remotely decrypting each layer of security.

## Images shown

- Sound/music: `PlayCustomSFX SFXStoryPointsSpent`

## Player options

- **"Continue"** (`UAFMysteriousKittenChaseAreaCShapeTeeTopAreaLeftPathGetItemBPickup`)
  - Leads to: [UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup.md)
  - Availability: always shown

## Full script

```
UAFVN SpendStoryPoints 2
PlayCustomSFX SFXStoryPointsSpent
```
