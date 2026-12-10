# UAFMysteriousKittenApproach

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 491 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenApproach`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenSeenAgain`.
- **Reached from:**
  - [UAFMysteriousKittenSeen](UAFMysteriousKittenSeen.md) (option: "Attempt to capture it")

## Conditions and variables checked

```
$option == UAFMysteriousKittenSeenAgain
#!$global.uaf_kitten_problem
#!$player.uaf_seen_again
```

Variables / flags checked: `$global.uaf_kitten_problem`, `$option`, `$player.uaf_seen_again`

Condition commands: `#!$global.uaf_kitten_problem`, `#!$player.uaf_seen_again`

Variables / flags set:

```
$player.uaf_seen_again = true
```

## Text shown

> As you approach the kitten, it scurries away like a bolt of lightning. You decided to play a game and chase the creature.

## Images shown

_No image change._

## Player options

- **""Not so fast!""** (`UAFMysteriousKittenChaseOutside`)
  - Leads to: [UAFMysteriousKittenChaseIt](UAFMysteriousKittenChaseIt.md)
  - Availability: always shown

## Full script

```
$player.uaf_seen_again = true
```
