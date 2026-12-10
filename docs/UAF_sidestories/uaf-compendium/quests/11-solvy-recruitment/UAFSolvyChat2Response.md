# UAFSolvyChat2Response

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1438 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyChat2Response`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyChat2Opt`.
- **Reached from:**
  - [UAFSolvyChat2](UAFSolvyChat2.md) (option: ""What's your favorite snack?"")

## Conditions and variables checked

```
$id == uaf_capt_solvernia
$option == UAFSolvyChat2Opt
```

Variables / flags checked: `$id`, `$option`

Variables / flags set:

```
$player.UAFUsedSolvyChat2 = true
$player.UAFHasInitiatedSmallTalk = true 1
```

## Text shown

> "My favourite snack huh?" Solvernia raises an eyebrow and turns around, glancing over the window where you could see a bright orange glow of New November City on the planet surface. Then somehow the ceiling light turns on brightly over her head just as soon as she figured something out.
>
> "Well, I heard a lot about the famous Auroran pastries and always wondered what do they taste like! If you could get me a couple of them like let's say... 200 Chocolate Donuts! and send them over to my ship. I would be grateful hehe~" Solvernia said happily while tilting her head.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
SetTextHighlights "200 Chocolate Donuts"
$player.UAFUsedSolvyChat2 = true
$player.UAFHasInitiatedSmallTalk = true 1
FireAll PopulateOptions
```
