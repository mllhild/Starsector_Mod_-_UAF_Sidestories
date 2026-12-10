# UAFssatOfferTextContact

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 962 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFssatOfferTextContact`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_ssat_start`.
- **Reached from:**
  - [UAFssatOfferOption](UAFssatOfferOption.md) (option: "Ask about deploying the observation package (Special)")

## Conditions and variables checked

```
$option == uaf_ssat_start
```

Variables / flags checked: `$option`

Variables / flags set:

```
$missionId = UAFAlexandraSpysatDeploymentMission
```

## Text shown

> "The mission: enter a standard orbit of $ssat_marketName in the $ssat_systemName. Then deploy the spy satellite package while unobserved. I repeat, it is critical that no patrols be tracking your fleet at this stage. Once deployed, the spysat has stealth capabilities which make detection unlikely."
>
> "Simple. Your reward for mission completion would be $ssat_reward credits. Of course my organization could not risk carrying out this mission with flagged vessels. That is why we have come to you. Do you accept?"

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
$missionId = UAFAlexandraSpysatDeploymentMission
SetTextHighlights $ssat_reward
Call $ssat_ref showMap "Target: $ssat_marketName"
```
