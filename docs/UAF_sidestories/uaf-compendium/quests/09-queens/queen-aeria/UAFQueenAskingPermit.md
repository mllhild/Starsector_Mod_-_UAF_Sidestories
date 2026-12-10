# UAFQueenAskingPermit

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1205 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskingPermit`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenAskPermit`.
- **Reached from:**
  - [UAFQueenAskPermit](UAFQueenAskPermit.md) (option: "Ask for access for the November Surplus Logistics")

## Conditions and variables checked

```
$option == UAFQueenAskPermit
```

Variables / flags checked: `$option`

## Text shown

> "I see that you would like to requisition some of our proprietary military assets, but unfortunately, we only grant November hardware clearance to our closest allies. I'm sure you understand why."
>
> "However, there's nothing stopping you from earning my favor. Perhaps if you could bring me a rare and exquisite delicacy to enjoy. Something that would remind me of home..." The Queen's eyes softened and drifted towards a frame on her desk. Pictured was a young Aeria Charlotte, probably before she was queen, smiling bright with an ice cream cone in her hands. The buildings around her looked like they were built in the previous era, and there was a pasture as green as Terran grass. But that couldn't be. Nobody from Earth could possibly be in the Persean Sector today. Was this the world that the Aurorans claimed to have come from?
>
> You didn't dwell on the paradox for long. It would have to be a question for another time. For now, you're content with knowing that November surplus was just one special dessert away.

## Images shown

_No image change._

## Player options

- **"Nevermind"** (`UAFQueenAskDone`)
  - Leads to: [UAFQueenAskingPermitDone](UAFQueenAskingPermitDone.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "something rare and exquisite delicacy"
```
