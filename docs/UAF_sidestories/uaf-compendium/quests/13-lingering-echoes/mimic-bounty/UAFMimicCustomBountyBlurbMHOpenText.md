# UAFMimicCustomBountyBlurbMHOpenText

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1693 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyBlurbMHOpenText`

## How it starts / trigger

- **Trigger:** `MHOpenText`
- **Reached from:**
  - [UafOpenMhubOptionSel](../../12-keycards-sophia-crates-misc/UafOpenMhubOptionSel.md) (script: "FireBest MHOpenText") _[Keycard store, Sophia, crates and misc hooks]_

## Conditions and variables checked

```
$isPerson
$id == uaf_rear_admiral_davos_tamor
```

Variables / flags checked: `$id`, `$isPerson`

## Text shown

> $HeOrShe looks thoughtful, "Give me just a moment..."
> OR
> "Let's see here," $heOrShe taps at $hisOrHer datapad.
> OR
> $personName nods and you see light flicker over $hisOrHer face as $heOrShe scrolls the contents of a holo display.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest ContactPreMissionListText` (generic/shared menu trigger)

## Full script

```
FireBest ContactPreMissionListText
```
