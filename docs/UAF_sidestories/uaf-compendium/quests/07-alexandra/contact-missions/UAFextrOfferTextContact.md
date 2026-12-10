# UAFextrOfferTextContact

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 948 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFextrOfferTextContact`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_extr_start`.
- **Reached from:**
  - [UAFextrOfferOption](UAFextrOfferOption.md) (option: "Auroran operative rescue mission (Special)")

## Conditions and variables checked

```
$option == uaf_extr_start
$extr_variation == COLONY
```

Variables / flags checked: `$extr_variation`, `$option`

Variables / flags set:

```
$missionId = UAFAlexandraExtractionMission
```

## Text shown

> "Captain $playerName," $heOrShe says. "As I said, we need the operative extracted from $extr_marketName. Command has authorized a payment of $extr_reward credits for a successful mission." Alexandra crosses her arms.
>
> "They may be expecting you. I suggest you do this in a surreptitious way. We do have fair intel on their defensive capabilities," $personName says, fingers moving rapidly to transfer a datafile for your inspection - a very detailed intel report.
>
> You quickly review the contents and estimate that you'd need around $extr_marines marines to carry off the operation.

## Images shown

_No image change._

## Player options

- **"Accept"** (`contact_accept`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown
- **"Decline"** (`contact_decline`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
$missionId = UAFAlexandraExtractionMission
Highlight $extr_reward $extr_marines
Call $extr_ref showMap "Target: $extr_marketName"
```
