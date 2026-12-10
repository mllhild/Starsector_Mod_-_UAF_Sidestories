# UAFMysteriousKittenChaseEndStartBuilding

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 577 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuilding`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuilding`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStart](UAFMysteriousKittenChaseEndStart.md) (option: "Walk up towards the structure")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuilding
```

Variables / flags checked: `$option`

## Text shown

> As you approach the structure, you notice that you aren't alone. You see a woman looking up at the strange structure. She seems to be lost in her own world.
>
> You call out to her.

## Images shown

_No image change._

## Player options

- **""...Nia Aurora?""** (`UAFMysteriousKittenStrangeBuildingNia`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNia](UAFMysteriousKittenChaseEndStartBuildingNia.md)
  - Availability: always shown

## Full script

```
(empty)
```
