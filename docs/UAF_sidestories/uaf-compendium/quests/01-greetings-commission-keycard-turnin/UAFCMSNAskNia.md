# UAFCMSNAskNia

_Quest line: Fleet greetings, Nia commission intro, keycard turn-in · rules.csv row 12 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFCMSNAskNia`

## How it starts / trigger

- **Trigger:** `CMSNAskNia`
- **Reached from:**
  - [cmsn_meetsCriteria_uaf](cmsn_meetsCriteria_uaf.md) (script: "FireAll CMSNAskNia")

## Conditions and variables checked

```
$faction.id == uaf
```

Variables / flags checked: `$faction.id`

Variables / flags set:

```
$player.hasUAFRecommendation = true
```

## Text shown

> "Ah, I see - you're certainly qualified to participate in our program according to your most recent contribution and friendly actions towards our cause. I'm sure the Queen would be pleased to know there's a local Domain starship captain who wished to serve and assist her." 
>
> "If you are interested in having a UAF Commission, you can go to "Aurora Diplomatic Bureau" in Vermilion Station and issue the commission permit from there. You'll have my recommendation."

Extra text added by script:

```
AddTextSmall "You received recommendation from $PersonRank $personLastName"
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
$player.hasUAFRecommendation = true
UAFRecommendation SetRecommendation
AddTextSmall "You received recommendation from $PersonRank $personLastName"
```
