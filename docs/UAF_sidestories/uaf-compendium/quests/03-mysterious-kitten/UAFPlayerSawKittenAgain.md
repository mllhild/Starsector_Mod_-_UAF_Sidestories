# UAFPlayerSawKittenAgain

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 475 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFPlayerSawKittenAgain`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
$player.sawNiaKittenAlready
UAFHasTag uaf_hasKitten
UAFRelationCheck -1 51
!$hasAsked
```

Variables / flags checked: `$hasAsked`, `$id`, `$player.sawNiaKittenAlready`

Condition commands: `UAFHasTag`, `UAFRelationCheck`

Variables / flags set:

```
$hasAsked = true 1
```

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I can see her being adventurous again..""** (`UAFKittenAskAgain`)
  - Leads to: [UAFNiaAskedAboutKittenAgain](UAFNiaAskedAboutKittenAgain.md)
  - Availability: always shown

## Full script

```
$hasAsked = true 1
```
