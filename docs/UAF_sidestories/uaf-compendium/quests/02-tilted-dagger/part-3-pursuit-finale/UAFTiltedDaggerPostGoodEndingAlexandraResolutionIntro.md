# UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 460 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolution`.
- **Reached from:**
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate.md) (option: "Ask about the UAFS Resolution")
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2.md) (option: "Ask about the UAFS Resolution")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolution
```

Variables / flags checked: `$option`

## Text shown

> "Oh? We processed it for analysis. After that, we went about ironing out those dents it accumulated. Some things needed a very extensive refit. Actually, I'm glad you brought that up. Considering you were a good sport about the whole thing, would you be interested in purchasing the ship from us?
>
> For your good deeds, we'll sell it to you for two-hundred thousand credits. How does that sound?"

## Images shown

_No image change._

## Player options

- **""I'll take it.""** (`UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptA`)
  - Leads to: [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionA](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionA.md)
  - Availability:
    - set disabled by [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded.md) when `$player.credits < 200000`
    - tooltip: "You need 200,000 credits."
- **""Sorry, I must decline.""** (`UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptB`)
  - Leads to: [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionB](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionB.md)
  - Availability: always shown

Also runs: `FireBest UAFTiltedDaggerPostGoodEndingAlexandraOptionADisableIfNeeded` → [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded.md)

## Full script

```
SetTextHighlights "two-hundred thousand credits"
FireBest UAFTiltedDaggerPostGoodEndingAlexandraOptionADisableIfNeeded
```
