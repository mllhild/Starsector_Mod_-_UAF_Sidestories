# UAFMysteriousKittenChaseIt

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 493 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseIt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseOutside`.
- **Reached from:**
  - [UAFMysteriousKittenApproach](UAFMysteriousKittenApproach.md) (option: ""Not so fast!"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseOutside
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFProjectLynxMissionFindTheCat = true
```

## Text shown

> The little furball exits via the back of the bar. It is now aware that you are after it.

## Images shown

_No image change._

## Player options

- **"Follow it outside"** (`backToBar`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
BeginMission UAFProjectLynxMission
$global.UAFProjectLynxMissionFindTheCat = true
```
