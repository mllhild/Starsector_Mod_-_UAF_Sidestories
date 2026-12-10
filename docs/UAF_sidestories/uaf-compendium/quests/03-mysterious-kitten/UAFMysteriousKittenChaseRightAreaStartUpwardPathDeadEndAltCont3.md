# UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 561 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3`.
- **Reached from:**
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a.md) (option: "Dodge and escape!")
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2b](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2b.md) (option: "Dodge and escape!")
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c.md) (option: "Dodge and escape!")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3
```

Variables / flags checked: `$option`

## Text shown

> The shot has been fired. Luckily for you. You manage to dodge the point blank shot. The agitated woman can only look at you in disbelief, stunned.
>
> You take this rapidly escaping opportunity to escape, sprinting away from her.

Extra text added by script:

```
AddTextSmall "You have escaped death." good
```

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_uaf_gun_shot`

## Player options

- **"Keep running"** (`UAFMysteriousKittenChaseBeginAreaAUpwardPath`)
  - Leads to: [UAFMysteriousKittenChaseRightAreaStartUpwardPath](UAFMysteriousKittenChaseRightAreaStartUpwardPath.md)
  - Availability: always shown

## Full script

```
UAFModularSFXPlayer ui_uaf_gun_shot
AddTextSmall "You have escaped death." good
```
