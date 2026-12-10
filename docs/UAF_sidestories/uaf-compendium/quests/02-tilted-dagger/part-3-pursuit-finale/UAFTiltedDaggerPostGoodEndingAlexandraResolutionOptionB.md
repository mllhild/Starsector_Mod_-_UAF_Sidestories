# UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionB

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 463 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptB`.
- **Reached from:**
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro](UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro.md) (option: ""Sorry, I must decline."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptB
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPostGoodEndingAlexandraOfferAcceptDecline = true
```

## Text shown

> "A shame. She would have made a fine addition to your fleet."

## Images shown

_No image change._

## Player options

- **"Cut the comm link"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
$player.UAFTiltedDaggerPostGoodEndingAlexandraOfferAcceptDecline = true
```
