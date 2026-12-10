# UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 3: Pursuit (finale) · rules.csv row 462 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptA`.
- **Reached from:**
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro](UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro.md) (option: ""I'll take it."")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPostGoodEndingAlexandraAskAboutResolutionOptA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerPostGoodEndingAlexandraOfferAcceptDecline = true
```

## Text shown

> "Glad to hear it. It would have taken a bit of time to find a new captain and a crew for the ship. So I appreciate your decisive response. I'll send you the necessary documentation and you can depart with it within the day."

## Images shown

_No image change._

## Player options

- **"Thank her then cut the comm link"** (`defaultLeave`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
AddCredits -200000
AdjustRepPerson uaf_alexandra COOPERATIVE 3
UAFAddShip uaf_m_zepporia_strategic Resolution
$player.UAFTiltedDaggerPostGoodEndingAlexandraOfferAcceptDecline = true
```
