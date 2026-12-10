# UAFNiaResignConfirmed

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 858 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaResignConfirmed`

## How it starts / trigger

- **Trigger:** `CMSNResignConfirmed`
- Fired by the game or the mod's Java code whenever `CMSNResignConfirmed` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria
```

Variables / flags checked: `$id`

Variables / flags set:

```
$player.UAFNiaRecommendation = false
$player.UAFNiaRecommendationInt = false
$player.UAFNiaRecommendation2 = false
$player.betrayedUAF = true
```

## Text shown

> "Well, alright, your access to $theFaction 's Infrastructure and Facilities are now revoked, you are now free to go"
> The administrator has a disappointed look after hearing your decision, might not be the smartest thing to do in your career, hopefully nothing bad comes of it.

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AdjustRepActivePerson NEUTRAL -30
$player.UAFNiaRecommendation = false
$player.UAFNiaRecommendationInt = false
$player.UAFNiaRecommendation2 = false
$player.betrayedUAF = true
```
